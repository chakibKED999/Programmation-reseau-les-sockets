# Exercice 3 : Mise en oeuvre de TCP/IP Echo via Sockets TCP

## Principe
- Le serveur écoute sur le port TCP `5002` et accepte un client.
- Chaque ligne envoyée par le client lui est immédiatement renvoyée à l'identique par le serveur (*Echo*).
- Lorsque l'utilisateur saisit `"bye"` (ou en cas de fin de flux `null`), le client passe à la fermeture des flux et du socket, ce qui fait lire `null` côté serveur et termine proprement les deux programmes.

## Compilation et exécution
Voir [commande.txt](commande.txt).
