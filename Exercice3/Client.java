import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Exercice 3 - Client Echo TCP/IP.
 * Lit les saisies de l'utilisateur, les envoie au serveur et affiche l'écho renvoyé,
 * jusqu'à la saisie de "bye" ou null.
 */
public class Client {

    public static final String HOTE = "localhost";
    public static final int PORT = 5002;

    public static void main(String[] args) {
        String hote = (args.length > 0) ? args[0] : HOTE;

        Socket socket = null;
        BufferedReader in = null;
        PrintWriter out = null;
        BufferedReader clavier = null;

        try {
            // 1. Créer un socket client et se connecter au port du serveur
            socket = new Socket(hote, PORT);
            System.out.println("Connecté au serveur Echo (" + hote + ":" + PORT + "). Tapez 'bye' pour quitter.");

            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);
            clavier = new BufferedReader(new InputStreamReader(System.in));

            // 6. Répéter les étapes 2 à 5
            while (true) {
                // 2. Obtenir les données de l'utilisateur
                System.out.print("Message > ");
                String ligne = clavier.readLine();

                // 3. Si égal à "bye" ou null, passer à l'étape 7 (fermeture)
                if (ligne == null || "bye".equalsIgnoreCase(ligne.trim())) {
                    System.out.println("Déconnexion du client Echo.");
                    break;
                }

                // 4. Envoyer les données utilisateur au serveur
                out.println(ligne);

                // 5. Afficher les données renvoyées par le serveur
                String echo = in.readLine();
                if (echo == null) {
                    System.out.println("Connexion fermée par le serveur.");
                    break;
                }
                System.out.println("Écho serveur : " + echo);
            }
        } catch (IOException e) {
            System.err.println("Erreur client Echo : " + e.getMessage());
        } finally {
            // 7. Fermer les flux d'entrée et de sortie
            try {
                if (clavier != null) clavier.close();
                if (in != null) in.close();
                if (out != null) out.close();
                // 8. Fermer le socket client
                if (socket != null && !socket.isClosed()) socket.close();
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture : " + e.getMessage());
            }
        }
    }
}
