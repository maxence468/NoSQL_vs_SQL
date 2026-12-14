package Mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;

public class Mongo {

    private static final String URI = "mongodb://localhost:30001";
    private static final String DATABASE_NAME = "test";

    public static void insertMango(String nom, int age, String ville) {
        try (MongoClient mongoClient = MongoClients.create(URI)) {
            MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);

            database.runCommand(new Document("ping", 1));
            System.out.println("Connexion MongoDB réussie !");

            MongoCollection<Document> collection = database.getCollection("Client");

            Document doc = new Document("nom", nom)
                    .append("age", age)
                    .append("ville", ville);

            collection.insertOne(doc);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void insertManyMongo(List<Document> documents) {
        if (documents == null || documents.isEmpty()) {
            return;
        }

        try (MongoClient mongoClient = MongoClients.create(URI)) {
            MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);

            database.runCommand(new Document("ping", 1));
            System.out.println("Connexion MongoDB réussie !");

            MongoCollection<Document> collection = database.getCollection("Client");

            collection.insertMany(documents);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void afficherDocuments(MongoDatabase database, String nomCollection, boolean mesurerTemps) {
        MongoCollection<Document> collection = database.getCollection(nomCollection);
        System.out.println("Nombre de documents : " + collection.countDocuments());

        long debut = System.nanoTime();

        List<Document> documents = collection.find().into(new ArrayList<>());

        long duree = System.nanoTime() - debut;
        double dureeS = duree / 1_000_000;

        if (mesurerTemps) {
            System.out.println("Temps du find MongoDB : " + dureeS + " ms");
        }

        for (Document document : documents) {
            System.out.println(document.toJson());
        }
    }

    private static void afficherClientsParNom(MongoDatabase database, String nom) {
        MongoCollection<Document> collection = database.getCollection("Client");

        for (Document doc : collection.find(Filters.eq("nom", nom))) {
            System.out.println(doc.toJson());
        }
    }

    public static void main(String[] args) {
        try (MongoClient mongoClient = MongoClients.create(URI)) {
            MongoDatabase database = mongoClient.getDatabase(DATABASE_NAME);

            database.runCommand(new Document("ping", 1));
            System.out.println("Connexion MongoDB réussie !");

            afficherDocuments(database, "Client", true);
            afficherDocuments(database, "Commande", false);

            Mongo.insertMango("John", 34, "Paris");

            afficherClientsParNom(database, "John");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}