# NoSQL vs SQL

## Présentation

Projet de groupe visant à comparer les performances de PostgreSQL et MongoDB à partir d'un même jeu de données.

Pour le moment, les tests portent uniquement sur la table `clients`.

## Prérequis

- Java JDK
- Docker
- PostgreSQL et MongoDB
- Bibliothèques Java présentes dans le dossier `lib`

## Configuration

Copier le fichier `.env.exemple` vers `.env` :

```powershell
Copy-Item .env.exemple .env
```

Renseigner les informations de connexion dans le fichier `.env`.

Le fichier `.env` ne doit pas être envoyé sur Git.

## Compilation

Depuis la racine du projet :

```powershell
javac -cp ".;lib/*" -d . Main.java Mongo/Mongo.java postgres/ConnectionPOSTGRESQL.java
```

## Exécution

```powershell
java -cp ".;lib/*" Main
```

## Paramètres

Les paramètres sont modifiables dans `Main.java` :

```java
int nombreDeLigne = 3;
int tailleChaineCaractere = 30;
```

- `nombreDeLigne` : nombre de clients à générer.
- `tailleChaineCaractere` : longueur des chaînes aléatoires.
