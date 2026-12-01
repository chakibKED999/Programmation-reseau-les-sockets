# Exercice 1 : Date et heure du serveur via Sockets TCP

## Principe
1. Le serveur ouvre un `ServerSocket` sur le port `5000` et attend les connexions (`accept()`).
2. À chaque connexion :
   - Le serveur récupère la date et l'heure système (`LocalDateTime.now()`) et l'envoie au client.
   - Le client récupère son adresse IP locale avec `InetAddress.getLocalHost().getHostAddress()` et l'envoie au serveur.
   - Le serveur affiche les informations du client puis ferme les flux et le socket client, tout en restant en écoute pour le client suivant.
   - Le client affiche la date/heure reçue, puis ferme ses flux et son socket.

## Compilation et exécution
Voir [commande.txt](commande.txt).
