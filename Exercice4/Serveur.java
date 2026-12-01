import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

/**
 * Exercice 4 - Serveur Chat utilisant les sockets UDP (DatagramSocket).
 * Conformément à l'énoncé :
 *   - Le serveur associe son DatagramSocket à portClient (5003) pour recevoir les messages du client.
 *   - Le serveur envoie ses réponses vers le client sur portServeur (5004).
 */
public class Serveur {

    public static void main(String[] args) {
        // 1. Créer deux ports : port du serveur et port du client
        int portServeur = 5004;
        int portClient = 5003;

        DatagramSocket socket = null;
        BufferedReader clavier = null;

        try {
            // 2. Créer un socket de datagramme et l'associer au port client
            socket = new DatagramSocket(portClient);
            clavier = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("Serveur Chat UDP prêt (écoute sur port " + portClient + ", répond sur port " + portServeur + ")...");

            byte[] tamponReception = new byte[1024];

            // 8. Répéter les étapes 3 à 7 tant que le client envoie des messages
            while (true) {
                // 3. Créer un paquet de datagramme pour recevoir le message du client
                DatagramPacket paquetRecu = new DatagramPacket(tamponReception, tamponReception.length);

                // 4. Attendre les données du client et les accepter
                socket.receive(paquetRecu);

                // 5. Lire le message du client
                String messageClient = new String(
                        paquetRecu.getData(),
                        0,
                        paquetRecu.getLength(),
                        StandardCharsets.UTF_8
                );

                if ("end".equalsIgnoreCase(messageClient.trim()) || messageClient.trim().isEmpty()) {
                    System.out.println("Client : " + messageClient + " -> Fin du chat UDP.");
                    break;
                }
                System.out.println("Client : " + messageClient);

                // 6. Obtenir les données de l'utilisateur
                System.out.print("Serveur > ");
                String reponse = clavier.readLine();
                if (reponse == null) {
                    reponse = "end";
                }

                // 7. Créer un paquet de datagramme et envoyer le message via le port du serveur
                byte[] donneesEnvoi = reponse.getBytes(StandardCharsets.UTF_8);
                InetAddress adresseClient = paquetRecu.getAddress();
                DatagramPacket paquetEnvoi = new DatagramPacket(
                        donneesEnvoi,
                        donneesEnvoi.length,
                        adresseClient,
                        portServeur
                );
                socket.send(paquetEnvoi);

                if ("end".equalsIgnoreCase(reponse.trim())) {
                    System.out.println("Fin du chat demandée par le serveur.");
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur UDP : " + e.getMessage());
        } finally {
            // 9. Fermer le socket du serveur
            try {
                if (clavier != null) clavier.close();
            } catch (IOException ignored) {
            }
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("Socket serveur UDP fermé.");
            }
        }
    }
}
