package Mongo;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class Mongo {
    public static void main(String[] args) {
        String uri = "mongodb://localhost:30001";

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");

            
            database.runCommand(new Document("ping", 1));
            System.out.println("Connexion MongoDB réussie !");

            MongoCollection<Document> collection = database.getCollection("Clients");
            System.out.println("Nombre de documents : " + collection.countDocuments());

            FindIterable<Document> clients = collection.find();

            
            for (Document client : clients) {
                System.out.println(client.toJson());
            }

            for (Document client : clients) {
                System.out.println(
                    client.getString("prenom") + " " +
                    client.getString("nom") + " - " +
                    client.getString("ville")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}