import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Exercice 2 - Client TCP de communication interactive (chat).
 * Envoie un message saisi par l'utilisateur au serveur et affiche sa réponse,
 * jusqu'à l'envoi du message "end".
 */
public class Client {

    public static final String HOTE = "localhost";
    public static final int PORT = 5001;

    public static void main(String[] args) {
        String hote = (args.length > 0) ? args[0] : HOTE;

        Socket socket = null;
        BufferedReader in = null;
        PrintWriter out = null;
        BufferedReader clavier = null;

        try {
            // 1. Créer un socket client et se connecter au port du serveur
            socket = new Socket(hote, PORT);
            System.out.println("Connecté au serveur TCP (" + hote + ":" + PORT + "). Tapez 'end' pour quitter.");

            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            clavier = new BufferedReader(new InputStreamReader(System.in));

            // 4. Répéter les étapes 2 et 3 jusqu'à ce que le chat se termine avec "end"
            while (true) {
                // 2. Recevoir un message de l'utilisateur et l'envoyer au serveur
                System.out.print("Client > ");
                String message = clavier.readLine();
                if (message == null) {
                    message = "end";
                }
                out.println(message);

                if ("end".equalsIgnoreCase(message.trim())) {
                    System.out.println("Fermeture de la session de chat.");
                    break;
                }

                // 3. Lire la réponse du serveur et l'afficher
                String reponse = in.readLine();
                if (reponse == null) {
                    System.out.println("Le serveur a fermé la connexion.");
                    break;
                }
                System.out.println("Serveur : " + reponse);
            }
        } catch (IOException e) {
            System.err.println("Erreur client : " + e.getMessage());
        } finally {
            // 5. Fermer tous les flux d'entrée / sortie
            try {
                if (clavier != null) clavier.close();
                if (in != null) in.close();
                if (out != null) out.close();
                // 6. Fermer le socket client
                if (socket != null && !socket.isClosed()) socket.close();
            } catch (IOException e) {
                System.err.println("Erreur fermeture client : " + e.getMessage());
            }
        }
    }
}
