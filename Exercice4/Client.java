import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

/**
 * Exercice 4 - Client Chat utilisant les sockets UDP (DatagramSocket).
 * Conformément à l'énoncé :
 *   - Le client associe son DatagramSocket à portServeur (5004) pour recevoir les réponses.
 *   - Le client envoie ses messages vers l'IP du serveur et portClient (5003).
 */
public class Client {

    public static void main(String[] args) {
        String hote = (args.length > 0) ? args[0] : "localhost";

        // 1. Créer deux ports : port du serveur et port du client
        int portServeur = 5004;
        int portClient = 5003;

        DatagramSocket socket = null;
        BufferedReader clavier = null;

        try {
            // 2. Créer un socket datagramme et l'associer au port du serveur
            socket = new DatagramSocket(portServeur);
            InetAddress adresseServeur = InetAddress.getByName(hote);
            clavier = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Client Chat UDP prêt (écoute sur port " + portServeur + ", envoie vers " + hote + ":" + portClient + "). Tapez 'end' pour quitter.");

            byte[] tamponReception = new byte[1024];

            // 7. Répéter les étapes 3 à 6 tant qu'il y a du texte à envoyer
            while (true) {
                // 3. Obtenir les données de l'utilisateur
                System.out.print("Client > ");
                String message = clavier.readLine();
                if (message == null || message.trim().isEmpty()) {
                    message = "end";
                }

                // 4. Créer un paquet de datagramme et envoyer les données avec l'IP du serveur et le port client
                byte[] donneesEnvoi = message.getBytes(StandardCharsets.UTF_8);
                DatagramPacket paquetEnvoi = new DatagramPacket(
                        donneesEnvoi,
                        donneesEnvoi.length,
                        adresseServeur,
                        portClient
                );
                socket.send(paquetEnvoi);

                if ("end".equalsIgnoreCase(message.trim())) {
                    System.out.println("Fin du chat UDP.");
                    break;
                }

                // 5. Créer un paquet de datagramme pour recevoir le message du serveur
                DatagramPacket paquetRecu = new DatagramPacket(tamponReception, tamponReception.length);
                socket.receive(paquetRecu);

                // 6. Lire la réponse du serveur et l'afficher
                String reponseServeur = new String(
                        paquetRecu.getData(),
                        0,
                        paquetRecu.getLength(),
                        StandardCharsets.UTF_8
                );
                System.out.println("Serveur : " + reponseServeur);

                if ("end".equalsIgnoreCase(reponseServeur.trim())) {
                    System.out.println("Le serveur a terminé le chat.");
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur client UDP : " + e.getMessage());
        } finally {
            // 8. Fermer le socket client
            try {
                if (clavier != null) clavier.close();
            } catch (IOException ignored) {
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("Socket client UDP fermé.");
            }
        }
    }
}
