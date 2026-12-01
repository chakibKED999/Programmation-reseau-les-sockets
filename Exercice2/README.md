# Exercice 2 : Communication client-serveur via Sockets TCP

## Principe
- Le serveur écoute sur le port TCP `5001` et accepte un client.
- En boucle :
  1. Le client saisit un message au clavier et l'envoie au serveur.
  2. Si le message vaut `"end"`, les deux programmes terminent la session proprement.
  3. Sinon, le serveur affiche le message, saisit une réponse au clavier et l'envoie au client, qui l'affiche à son tour.
- À la fin, les flux et sockets sont fermés des deux côtés.

## Compilation et exécution
Voir [commande.txt](commande.txt).
