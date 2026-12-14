package postgres;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import io.github.cdimascio.dotenv.Dotenv;

public class ConnectionPOSTGRESQL {
    private static final Dotenv env = Dotenv.load(); 

    private static final String url = env.get("DB_URL");
    private static final String user = env.get("DB_USER");
    private static final String password = env.get("DB_PASSWORD");

    public static void selectTout() {
        try {
            // 1. Charger le driver
            Class.forName("org.postgresql.Driver");

            // 2. Établir la connexion
            Connection conn = DriverManager.getConnection(url, user, password);

            // 3. Créer le statement et exécuter la requête
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM clients");

            // 4. Traiter les résultats
            while (rs.next()) {
                System.out.println(rs.getString("nom"));
            }

            // 5. Fermer les ressources
            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void inserer(String requete) {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            int result = stmt.executeUpdate(requete);
            if (result > 0) {
                System.out.println("insert fait");
            }

            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
