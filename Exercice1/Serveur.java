import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Exercice 1 - Serveur TCP Date et Heure.
 * Envoie la date et l'heure système au client, lit l'adresse IP envoyée par le client
 * et affiche les détails de la connexion client.
 */
public class Serveur {

    public static final int PORT = 5000;

    public static void main(String[] args) {
        // Paramètre optionnel : nombre maximal de clients à servir (-1 = infini jusqu'à Ctrl+C)
        int maxClients = (args.length > 0) ? Integer.parseInt(args[0]) : -1;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        ServerSocket serverSocket = null;
        try {
            // 1. Créer un socket de serveur et l'associer au port
            serverSocket = new ServerSocket(PORT);
            System.out.println("Serveur Date/Heure TCP démarré sur le port " + PORT + "...");

            int compteur = 0;
            // 6. Répéter les étapes 2 à 5 jusqu'à l'arrêt du serveur
            while (maxClients == -1 || compteur < maxClients) {
                // 2. Écouter et accepter une nouvelle connexion cliente
                Socket clientSocket = serverSocket.accept();
                compteur++;

                BufferedReader in = null;
                PrintWriter out = null;
                try {
                    out = new PrintWriter(clientSocket.getOutputStream(), true);
                    in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

                    // 3. Envoyer la date et l'heure du serveur au client
                    String dateHeure = LocalDateTime.now().format(format);
                    out.println(dateHeure);

                    // 4. Lire l'adresse IP envoyée par le client
                    String ipClient = in.readLine();

                    // 5. Afficher les détails du client
                    System.out.println("=== Client #" + compteur + " connecté ===");
                    System.out.println("Adresse IP envoyée par le client : " + ipClient);
                    System.out.println("Adresse socket détectée          : " + clientSocket.getInetAddress().getHostAddress());
                    System.out.println("Port distant                     : " + clientSocket.getPort());
                    System.out.println("Date/heure envoyée               : " + dateHeure);
                } finally {
                    // 7. Fermer tous les flux et le socket client
                    if (in != null) in.close();
                    if (out != null) out.close();
                    clientSocket.close();
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        } finally {
            // 8. Fermer le socket du serveur
            if (serverSocket != null && !serverSocket.isClosed()) {
                try {
                    serverSocket.close();
                    System.out.println("Socket serveur fermé.");
                } catch (IOException e) {
                    System.err.println("Erreur lors de la fermeture du serveur : " + e.getMessage());
                }
            }
        }
    }
}
