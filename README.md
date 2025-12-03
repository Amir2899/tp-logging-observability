# TP3 : Logging et Observabilité - Application de Gestion de Stock

Auteur : IDRIGUENE Amir  
Date :03 Décembre 2025

---

##  Description du Projet

Ce projet est une application backend Java (Spring Boot) instrumentée pour démontrer les concepts avancés de journalisation et d'observabilité. Elle simule une gestion de stock de produits informatiques.



##  Prérequis Techniques

Pour faire fonctionner ce projet, vous avez besoin de :
* **Java JDK 17** ou supérieur.
* **Maven** (inclus ou installé).
* **MySQL** (via XAMPP, WAMP ou Docker).
* **Serveur Zipkin** (fichier `.jar` exécutable).

---
### 1. Récupération du code source
Vous pouvez récupérer le projet depuis GitHub via la commande suivante :

git clone https://github.com/Amir2899/tp-logging-observability.git

##  Installation et Configuration

### 1. Configuration de la Base de Données (MySQL)
L'application utilise une base de données MySQL locale.

1.  Démarrez votre serveur MySQL (via XAMPP/WAMP).
2.  Créez une base de données vide nommée : `profiling_db`.sql
    CREATE DATABASE profiling_db;
    ```
3.  **(Optionnel)** Pour peupler la base avec des données de test, vous pouvez importer le fichier **`init_db.sql`** fourni à la racine du projet.
    * *Sinon, les tables seront créées automatiquement au démarrage grâce à `ddl-auto=update`.*
4.  Vérifiez les identifiants dans `src/main/resources/application.properties` (Par défaut : `root` / sans mot de passe).

### 2. Démarrage du Serveur de Tracing (Zipkin)
Pour visualiser les traces (Exercice 2), Zipkin doit tourner en arrière-plan.

1.  Placez le fichier `zipkin-server-x.x.x-exec.jar` à la racine du projet.
2.  Ouvrez un terminal dans ce dossier et lancez :
    ```bash
    java -jar zipkin-server-3.4.2-exec.jar
    ```
3.  Vérifiez que Zipkin est accessible sur : [http://localhost:9411].

---

##  Démarrage de l'Application

1.  Ouvrez le projet dans votre IDE (IntelliJ IDEA / Eclipse).
2.  Assurez-vous que les dépendances Maven sont bien chargées (`mvn clean install`).
3.  Exécutez la classe principale :
    **`com.tp.profiling.LoggingProfilingApp`**
4.  L'application démarrera sur le port **8080**.

Accédez à l'interface Web :  **[http://localhost:8080](http://localhost:8080)**

---

##  Scénarios de Test (Exercice 1)

L'application permet de définir des profils d'utilisateurs basés sur leurs actions. Utilisez l'interface Web en changeant l'ID utilisateur en haut à gauche.

### Scénario 1 : Le Visiteur (User 10)
* Connectez-vous avec l'ID **10**.
* Cliquez plusieurs fois sur le bouton **"Actualiser"** (READ).
* Ne faites aucune modification.

### Scénario 2 : L'Administrateur (User 20)
* Connectez-vous avec l'ID **20**.
* Utilisez le formulaire pour **Ajouter** un produit.
* Utilisez le bouton **Modifier** puis **Supprimer** sur des produits.

### Scénario 3 : L'Acheteur Luxe (User 30)
* Connectez-vous avec l'ID **30**.
* Utilisez la zone de recherche pour chercher des ID de produits coûteux (ex: ID 1 ou 3 si prix > 100€).

---

##  Analyse des Résultats

### 1. Voir les Logs JSON
Les logs sont générés dans le dossier du projet :
**`logs/profiling.json`**
Vous y verrez des entrées structurées avec `userId`, `action_type`, et `product_price`.

### 2. Exécuter l'Analyseur de Profils 
Pour vérifier si l'algorithme détecte bien les profils définis ci-dessus :
1.  Arrêtez l'application principale (optionnel, mais recommandé pour flusher les logs).
2.  Lancez la classe Java : **`com.tp.profiling.ProfileAnalyzer`**.
3.  Regardez la console. Vous devriez voir :
    > User 10 : PROFIL VISITEUR
    > User 20 : PROFIL ADMINISTRATEUR
    > User 30 : PROFIL ACHETEUR LUXE

---

##  Visualisation des Traces 

Pour voir les performances et le cheminement des requêtes :
1.  Assurez-vous d'avoir généré du trafic sur l'interface Web.
2.  Allez sur le tableau de bord Zipkin : [http://localhost:9411](http://localhost:9411).
3.  Cliquez sur le bouton bleu **"RUN QUERY"**.
4.  Vous verrez les traces du service `profiling-app`. Cliquez sur **SHOW** pour voir le détail (Temps Controller vs Temps Database).

---

