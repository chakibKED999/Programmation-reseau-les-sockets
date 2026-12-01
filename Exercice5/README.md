# Exercice 5 : Implémentation Serveur / Client DNS à l'aide de Sockets UDP

## Principe
- Le serveur DNS maintient deux tableaux parallèles (`hotes[]` et `adressesIP[]`) et écoute sur le port UDP `5005`.
- Domaines préenregistrés dans le serveur :
  - `google.com` → `142.250.179.14`
  - `yahoo.com` → `74.6.231.20`
  - `facebook.com` → `157.240.22.35`
  - `github.com` → `140.82.121.4`
  - `localhost` → `127.0.0.1`
  - `univ-boumerdes.dz` → `193.194.80.1`
- Le client saisit un nom de domaine, l'envoie en UDP au serveur, puis affiche l'adresse IP reçue ou `"Le domaine n'existe pas"`.

## Compilation et exécution
Voir [commande.txt](commande.txt).
