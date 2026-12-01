import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Exercice 2 - Serveur TCP de communication interactive (chat).
 * Lit le message du client, saisit une réponse au clavier et l'envoie,
 * jusqu'à ce que le client envoie "end".
 */
public class Serveur {

    public static final int PORT = 5001;

    public static void main(String[] args) {
        ServerSocket serverSocket = null;
        Socket clientSocket = null;
        BufferedReader in = null;
        PrintWriter out = null;
        BufferedReader clavier = null;

        try {
            // 1. Créer un socket de serveur et l'associer au port
            serverSocket = new ServerSocket(PORT);
            System.out.println("Serveur Chat TCP en attente sur le port " + PORT + "...");

            // 2. Écouter et accepter la connexion du client
            clientSocket = serverSocket.accept();
            System.out.println("Client connecté : " + clientSocket.getInetAddress().getHostAddress());

            in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            out = new PrintWriter(clientSocket.getOutputStream(), true);
            clavier = new BufferedReader(new InputStreamReader(System.in));

            // 5. Répéter les étapes 3 et 4 jusqu'à ce que le client envoie "end"
            while (true) {
                // 3. Lire le message du client et l'afficher
                String messageClient = in.readLine();
                if (messageClient == null || "end".equalsIgnoreCase(messageClient.trim())) {
                    System.out.println("Client : " + (messageClient == null ? "(déconnecté)" : messageClient));
                    System.out.println("Fin de la conversation demandée par le client.");
                    break;
                }
                System.out.println("Client : " + messageClient);

                // 4. Recevoir un message de l'utilisateur et l'envoyer au client
                System.out.print("Serveur > ");
                String reponseServeur = clavier.readLine();
                if (reponseServeur == null) {
                    reponseServeur = "end";
                }
                out.println(reponseServeur);
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        } finally {
            // 6. Fermer tous les flux
            try {
                if (clavier != null) clavier.close();
                if (in != null) in.close();
                if (out != null) out.close();
                // 7. Fermer le socket client et le socket serveur
                if (clientSocket != null && !clientSocket.isClosed()) clientSocket.close();
                if (serverSocket != null && !serverSocket.isClosed()) serverSocket.close();
                System.out.println("Serveur fermé.");
            } catch (IOException e) {
                System.err.println("Erreur fermeture serveur : " + e.getMessage());
            }
        }
    }
}
