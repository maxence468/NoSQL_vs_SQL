import java.util.Random;
import postgres.ConnectionPOSTGRESQL;

public class Main {

    public static String genererChaine(int taille) {
        String liste = "azertyuiopqsdfghjklmwxcvbn";
        Random r = new Random();
        String result = "";
        for (int i = 0; i < taille; i++) {
            int indice = r.nextInt(liste.length());
            char lettre = liste.charAt(indice);
            result += lettre;
        }
        return result;
    }

    public static void main(String[] args) {
        int nombreDeLigne = 1;
        int tailleChaineCaractere = 30;

        for (int i = 0; i < nombreDeLigne; i++) {
            ConnectionPOSTGRESQL.inserer(genererChaine(tailleChaineCaractere), genererChaine(tailleChaineCaractere), genererChaine(tailleChaineCaractere));
        }
        ConnectionPOSTGRESQL.connecter();
    }

    
}
