import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Exercice 3 - Serveur Echo TCP/IP.
 * Lit les données envoyées par le client et les lui renvoie telles quelles,
 * jusqu'à ce que "bye" ou null soit lu.
 */
public class Serveur {

    public static final int PORT = 5002;

    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        BufferedReader in = null;
        PrintWriter out = null;

        try {
            // 1. Créer un socket de serveur et l'associer au port
            serverSocket = new ServerSocket(PORT);
            System.out.println("Serveur Echo TCP en attente sur le port " + PORT + "...");

            // 2. Écouter et accepter une nouvelle connexion cliente
            clientSocket = serverSocket.accept();
            System.out.println("Client connecté : " + clientSocket.getInetAddress().getHostAddress());

            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);

            // 5. Répéter lecture + renvoi jusqu'à ce que "bye" ou null soit lu
            while (true) {
                // 3. Lire les données du client
                String message = in.readLine();
                if (message == null || "bye".equalsIgnoreCase(message.trim())) {
                    System.out.println("Fin de l'écho (reçu : " + message + ").");
                    break;
                }

                System.out.println("Reçu du client : " + message);

                // 4. Renvoyer les données au client (Echo)
                out.println(message);
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur Echo : " + e.getMessage());
        } finally {
            // 6. Fermer tous les flux
            try {
                if (in != null) in.close();
                if (out != null) out.close();
                // 7. Fermer le socket client et le socket du serveur
                if (clientSocket != null && !clientSocket.isClosed()) clientSocket.close();
                if (serverSocket != null && !serverSocket.isClosed()) serverSocket.close();
                System.out.println("Serveur Echo fermé.");
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture : " + e.getMessage());
            }
        }
    }
}
