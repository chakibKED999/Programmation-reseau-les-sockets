# Exercice 4 : Programme Chat Serveur / Client utilisant UDP

## Principe des deux ports (conformément à l'énoncé)
L'énoncé utilise deux variables de port distinctes afin d'éviter un conflit de liaison sur la même machine (`localhost`) :
- `portClient = 5003` : le **Serveur** lie son `DatagramSocket` à `portClient` (`new DatagramSocket(portClient)`) et le **Client** y envoie ses datagrammes.
- `portServeur = 5004` : le **Client** lie son `DatagramSocket` à `portServeur` (`new DatagramSocket(portServeur)`) et le **Serveur** y renvoie ses réponses.

Saisissez `"end"` pour clore la session de chat UDP proprement des deux côtés.

## Compilation et exécution
Voir [commande.txt](commande.txt).
