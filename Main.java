import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.bson.Document;

import Mongo.Mongo;
import postgres.ConnectionPOSTGRESQL;

public class Main {

    public static String genererChaine(int taille) {
        String liste = "azertyuiopqsdfghjklmwxcvbn";
        Random r = new Random();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < taille; i++) {
            int indice = r.nextInt(liste.length());
            char lettre = liste.charAt(indice);
            result.append(lettre);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        int nombreDeLigne = 3;
        int tailleChaineCaractere = 30;

        StringBuilder requetePosgres = new StringBuilder("insert into clients (nom, email, ville) VALUES");
        List<Document> nouveauxClients = new ArrayList<>();

        for (int i = 0; i < nombreDeLigne; i++) {
            String nom = genererChaine(tailleChaineCaractere);
            String email = genererChaine(tailleChaineCaractere);
            String ville = genererChaine(tailleChaineCaractere);

            requetePosgres.append("('" + nom +"', '"+ email + "', '"+ ville + "')");
            if(i != nombreDeLigne - 1 ){
                requetePosgres.append(",");
            }

            nouveauxClients.add(new Document("nom", nom).append("age", email).append("ville", ville));
        }
        ConnectionPOSTGRESQL.inserer(requetePosgres.toString());

        ConnectionPOSTGRESQL.selectTout();

        Mongo.insertManyMongo(nouveauxClients);

        Mongo.main(args);
    }

    
}