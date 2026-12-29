# MessagerieApp

Messagerie instantanée de bureau en Java : un serveur, plusieurs clients JavaFX, et des messages qui passent par le réseau.

Projet d'étude de Licence 3 Génie Logiciel (Groupe ISI, Dakar), réalisé en binôme.

## Fonctions

- Inscription et connexion, avec des mots de passe hachés (BCrypt)
- Messages privés en temps réel
- Messages gardés pour un contact hors ligne, puis remis à sa connexion
- Historique d'une conversation
- Liste des contacts : en ligne, ou date de dernière connexion

## Technique

- Java 21, JavaFX 21
- Sockets TCP, un fil d'exécution par client, port 5000
- JPA / Hibernate 6 et MySQL
- Maven

## Lancer

Créer d'abord la base : `CREATE DATABASE messagerie_db;`

| Variable | Valeur par défaut |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/messagerie_db` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | vide |
| `MESSAGERIE_SERVEUR` | `localhost` (adresse du serveur, côté client) |

1. Lancer la classe `com.messagerie.messagerieapp.server.Server`.
2. Lancer un client par utilisateur : `./mvnw javafx:run`.

## Limite connue

Les échanges ne sont pas chiffrés : l'application est faite pour un réseau local.
