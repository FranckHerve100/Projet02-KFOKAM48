# Système de Gestion de Bibliothèque (Java & PostgreSQL)

[cite_start]Ce projet est une application console en Java permettant de gérer une bibliothèque[cite: 160]. [cite_start]Il utilise les concepts de la Programmation Orientée Objet (POO) et interagit avec une base de données PostgreSQL via JDBC[cite: 195, 248, 252].

## Fonctionnalités Principales

* [cite_start]**Gestion des Livres :** Ajouter, rechercher (par titre ou catégorie) et lister les livres[cite: 171, 172, 173].
* [cite_start]**Gestion des Membres :** Inscrire, supprimer et rechercher des membres[cite: 176, 177, 178].
* [cite_start]**Gestion des Emprunts :** Enregistrer les emprunts, gérer les retours et calculer automatiquement les pénalités de retard (100 F CFA par jour)[cite: 183, 184, 185, 193].

## Architecture du Projet

[cite_start]Le projet suit le modèle de conception DAO (Data Access Object) pour séparer la logique métier de l'accès aux données[cite: 259]:

* [cite_start]`src/` : Contient tout le code source Java (Modèles, DAO, Connexion DB, et le point d'entrée `Main.java`)[cite: 295].
* [cite_start]`resources/` : Contient le diagramme UML des classes (`classes_UML.pdf`) et les captures d'écran des tests d'exécution (`tests_execution.pdf`)[cite: 309, 310, 312].

## Prérequis

Avant d'exécuter le projet, assurez-vous d'avoir installé :
1.  **Java Development Kit (JDK)** (version 8 ou supérieure).
2.  [cite_start]**PostgreSQL** : Assurez-vous que le serveur est actif[cite: 250].
3.  [cite_start]**Driver JDBC PostgreSQL** : Le fichier `.jar` doit être ajouté à votre *classpath*[cite: 254, 255].

## Instructions d'Installation et d'Exécution

1.  **Configurer la base de données :**
    Ouvrez votre terminal PostgreSQL ou pgAdmin et exécutez le script SQL (fourni dans la documentation du code) pour créer la base `bibliotheque_db` et les tables `livre`, `membre`, et `emprunt`[cite: 249, 251].

2.  **Configurer la connexion :**
    Ouvrez le fichier `src/DBConnection.java` et mettez à jour les identifiants (utilisateur et mot de passe) pour correspondre à votre configuration locale PostgreSQL[cite: 296, 297].

3.  **Compiler et Exécuter :**
    Si vous utilisez un terminal sous Linux, compilez les fichiers Java en incluant le driver JDBC :
    ```bash
    javac -cp ".:postgresql-42.x.x.jar" src/*.java
    java -cp ".:postgresql-42.x.x.jar:src" Main
    ```
    *(Remplacez `postgresql-42.x.x.jar` par le nom exact du driver que vous avez téléchargé).*

## Livrables Inclus

* [cite_start]Code source commenté[cite: 263, 264].
* [cite_start]Diagramme UML (`resources/classes_UML.pdf`)[cite: 271, 275].
* [cite_start]Lien vers ce dépôt GitHub (`lien_github.txt`)[cite: 281].