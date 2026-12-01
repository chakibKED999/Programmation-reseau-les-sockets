import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

/**
 * Exercice 1 - Client TCP Date et Heure.
 * Se connecte au serveur, envoie son adresse IP locale et affiche la date/heure reçue.
 */
public class Client {

    public static final String HOTE = "localhost";
    public static final int PORT = 5000;

    public static void main(String[] args) {
        String hote = (args.length > 0) ? args[0] : HOTE;

        Socket socket = null;
        BufferedReader in = null;
        PrintWriter out = null;

        try {
            // 1. Créer un socket client et se connecter au port du serveur
            socket = new Socket(hote, PORT);

            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            // 2. Récupérer sa propre adresse IP via la fonction intégrée
            String monAdresseIP = InetAddress.getLocalHost().getHostAddress();

            // 3. Envoyer son adresse IP au serveur
            out.println(monAdresseIP);

            // 4. Lire et afficher la date et l'heure envoyées par le serveur
            String dateHeureServeur = in.readLine();
            System.out.println("Date et heure reçues du serveur : " + dateHeureServeur);
        } catch (IOException e) {
            System.err.println("Erreur client : " + e.getMessage());
        } finally {
            // 5. Fermer les flux d'entrée et de sortie
            try {
                if (in != null) in.close();
                if (out != null) out.close();
                // 6. Fermer le socket client
                if (socket != null && !socket.isClosed()) {
                    socket.close();
                }
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture : " + e.getMessage());
            }
        }
    }
}
