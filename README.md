# TP3 : Les Sockets en Java (`M1 IV - Prog Rés`)

Ce dossier contient l'implémentation complète des **5 premiers exercices** du TP3 sur la programmation réseau avec les sockets **TCP** et **UDP** en Java, selon l'énoncé [Tp3 sockets.pdf](Tp3%20sockets.pdf).

## Organisation des dossiers

| Dossier | Protocole | Sujet | Fichiers |
| --- | --- | --- | --- |
| **[Exercice1/](Exercice1/)** | TCP | Date/heure du serveur + adresse IP du client | `Serveur.java`, `Client.java`, `README.md`, [commande.txt](Exercice1/commande.txt) |
| **[Exercice2/](Exercice2/)** | TCP | Communication bidirectionnelle client-serveur (`"end"`) | `Serveur.java`, `Client.java`, `README.md`, [commande.txt](Exercice2/commande.txt) |
| **[Exercice3/](Exercice3/)** | TCP | Serveur Echo TCP/IP (`"bye"` ou `null`) | `Serveur.java`, `Client.java`, `README.md`, [commande.txt](Exercice3/commande.txt) |
| **[Exercice4/](Exercice4/)** | UDP | Programme chat client/serveur avec `DatagramSocket` | `Serveur.java`, `Client.java`, `README.md`, [commande.txt](Exercice4/commande.txt) |
| **[Exercice5/](Exercice5/)** | UDP | Serveur et client DNS local par sockets UDP | `Serveur.java`, `Client.java`, `README.md`, [commande.txt](Exercice5/commande.txt) |

## Principe d'exécution (2 terminaux)

Pour chaque exercice, il faut ouvrir **deux terminaux** (le serveur doit être démarré avant le client) :
1. **Terminal 1 (Serveur)** : compiler puis lancer `java -cp bin Serveur`
2. **Terminal 2 (Client)** : lancer `java -cp bin Client`

Les commandes exactes sont fournies dans le fichier `commande.txt` de chaque exercice.
