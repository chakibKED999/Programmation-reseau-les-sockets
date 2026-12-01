import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;

/**
 * Exercice 5 - Serveur DNS utilisant les sockets UDP.
 * Stocke une table de noms d'hôtes et d'adresses IP dans deux tableaux parallèles
 * et répond aux requêtes de résolution DNS des clients.
 */
public class Serveur {

    public static final int PORT = 5005;
    public static final String NON_TROUVE = "Le domaine n'existe pas";

    public static void main(String[] args) {
        // Paramètre optionnel : nombre maximal de requêtes à traiter (-1 = infini)
        int maxRequetes = (args.length > 0) ? Integer.parseInt(args[0]) : -1;

        // 1. Créer un tableau d'hôtes et son adresse IP dans un autre tableau
        String[] hotes = {
            "google.com",
            "yahoo.com",
            "facebook.com",
            "github.com",
            "localhost",
            "univ-boumerdes.dz"
        };
        String[] adressesIP = {
            "142.250.179.14",
            "74.6.231.20",
            "157.240.22.35",
            "140.82.121.4",
            "127.0.0.1",
            "193.194.80.1"
        };

        DatagramSocket socket = null;
        try {
            // 2. Créer un socket datagramme et le lier au port
            socket = new DatagramSocket(PORT);
            System.out.println("Serveur DNS UDP démarré sur le port " + PORT + "...");

            byte[] tamponReception = new byte[1024];
            int compteur = 0;

            // 8. Répéter les étapes 3 à 7 pour résoudre les demandes des clients
            while (maxRequetes == -1 || compteur < maxRequetes) {
                // 3. Créer un paquet de datagramme pour recevoir la demande du client
                DatagramPacket paquetRecu = new DatagramPacket(tamponReception, tamponReception.length);
                socket.receive(paquetRecu);
                compteur++;

                // 4. Lire le nom de domaine du client à résoudre
                String nomDomaine = new String(
                        paquetRecu.getData(),
                        0,
                        paquetRecu.getLength(),
                        StandardCharsets.UTF_8
                ).trim();
                System.out.println("Requête #" + compteur + " reçue pour le domaine : " + nomDomaine);

                // 5. Rechercher dans le tableau d'hôtes le nom de domaine demandé
                String reponse = NON_TROUVE;
                for (int i = 0; i < hotes.length; i++) {
                    if (hotes[i].equalsIgnoreCase(nomDomaine)) {
                        // 6. Si trouvé, récupérer l'adresse IP correspondante
                        reponse = adressesIP[i];
                        break;
                    }
                }
                System.out.println("Réponse envoyée : " + reponse);

                // 7. Créer un paquet de datagramme et envoyer l'adresse IP au client
                byte[] donneesEnvoi = reponse.getBytes(StandardCharsets.UTF_8);
                InetAddress adresseClient = paquetRecu.getAddress();
                int portClient = paquetRecu.getPort();
                DatagramPacket paquetEnvoi = new DatagramPacket(
                        donneesEnvoi,
                        donneesEnvoi.length,
                        adresseClient,
                        portClient
                );
                socket.send(paquetEnvoi);
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur DNS : " + e.getMessage());
        } finally {
            // 9. Fermer le socket du serveur
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("Socket serveur DNS fermé.");
            }
        }
    }
}
