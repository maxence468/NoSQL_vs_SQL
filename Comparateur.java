import Mongo.Mongo;
import postgres.ConnectionPOSTGRESQL;

public class Comparateur {
    public static void main(String[] args) {

        long debutMongo = System.nanoTime();
        Mongo.main(args);
        long tempsMongo = System.nanoTime() - debutMongo;
        double tmpMongo = tempsMongo /1_000_000;

        long debutPostgres = System.nanoTime();
        ConnectionPOSTGRESQL.selectTout();
        long tempsPostgres = System.nanoTime() - debutPostgres;
        double tmpPostgres = tempsPostgres /1_000_000;


        System.out.println("Temps MongoDB    : " + tmpMongo + " ms");
        System.out.println("Temps PostgreSQL : " + tmpPostgres + " ms");
    }
}
