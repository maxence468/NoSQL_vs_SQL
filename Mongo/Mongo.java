package Mongo;

//import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;

public class Mongo {
    public static void main(String[] args) {
        String uri = "mongodb://localhost:30001";

        try (MongoClient mongoClient = MongoClients.create(uri)) {
            MongoDatabase database = mongoClient.getDatabase("test");

            
            database.runCommand(new Document("ping", 1));
            System.out.println("Connexion MongoDB réussie !");

            MongoCollection<Document> collection = database.getCollection("Client");
            System.out.println("Nombre de documents : " + collection.countDocuments());

            //FindIterable<Document> clients = collection.find();
            long debut = System.nanoTime();

            List<Document> clients = collection.find().into(new ArrayList<>());

            long duree = System.nanoTime() - debut;
            double dureeS = duree / 1_000_000;


            System.out.println("Temps du find MongoDB : " + dureeS + " ms");
            
            for (Document client : clients) {
                System.out.println(client.toJson());
            }

            /*for (Document client : clients) {
                System.out.println(
                    client.getString("prenom") + " " +
                    client.getString("nom") + " - " +
                    client.getString("ville")
                );
            }*/

            MongoCollection<Document> collection2 = database.getCollection("Commande"); 
            System.out.println("Nombre de documents : " + collection2.countDocuments());

            List<Document> commandes = collection2.find().into(new ArrayList<>());
            
            for (Document commande : commandes) {
                System.out.println(commande.toJson());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}