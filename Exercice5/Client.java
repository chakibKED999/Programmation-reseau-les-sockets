import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

/**
 * Exercice 5 - Client DNS utilisant les sockets UDP.
 * Demande un nom de domaine à l'utilisateur, l'envoie au serveur DNS UDP
 * et affiche l'adresse IP correspondante ou "Le domaine n'existe pas".
 */
public class Client {

    public static final String HOTE_SERVEUR = "localhost";
    public static final int PORT_SERVEUR = 5005;

    public static void main(String[] args) {
        String hoteServeur = (args.length > 0) ? args[0] : HOTE_SERVEUR;

        DatagramSocket socket = null;
        BufferedReader clavier = null;

        try {
            // 1. Créer un socket de datagramme
            socket = new DatagramSocket();
            InetAddress adresseServeur = InetAddress.getByName(hoteServeur);
            clavier = new BufferedReader(new InputStreamReader(System.in));

            // 2. Obtenir le nom de domaine de l'utilisateur
            System.out.print("Entrez le nom de domaine à résoudre : ");
            String nomDomaine = clavier.readLine();
            if (nomDomaine == null) {
                nomDomaine = "";
            }
            nomDomaine = nomDomaine.trim();

            // 3. Créer un paquet de datagramme et envoyer le nom de domaine au serveur
            byte[] donneesEnvoi = nomDomaine.getBytes(StandardCharsets.UTF_8);
            DatagramPacket paquetEnvoi = new DatagramPacket(
                    donneesEnvoi,
                    donneesEnvoi.length,
                    adresseServeur,
                    PORT_SERVEUR
            );
            socket.send(paquetEnvoi);

            // 4. Créer un paquet de datagramme pour recevoir le message du serveur
            byte[] tamponReception = new byte[1024];
            DatagramPacket paquetRecu = new DatagramPacket(tamponReception, tamponReception.length);
            socket.receive(paquetRecu);

            // 5. Lire la réponse du serveur
            String reponse = new String(
                    paquetRecu.getData(),
                    0,
                    paquetRecu.getLength(),
                    StandardCharsets.UTF_8
            ).trim();

            // 6. Si l'adresse IP ne s'affiche pas, afficher "Le domaine n'existe pas"
            if (reponse.isEmpty() || Serveur.NON_TROUVE.equalsIgnoreCase(reponse)) {
                System.out.println("Le domaine n'existe pas");
            } else {
                System.out.println("Adresse IP de " + nomDomaine + " : " + reponse);
            }
        } catch (IOException e) {
            System.err.println("Erreur client DNS : " + e.getMessage());
        } finally {
            // 7. Fermer le socket client (et le flux clavier)
            try {
                if (clavier != null) clavier.close();
            } catch (IOException ignored) {
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }
}
