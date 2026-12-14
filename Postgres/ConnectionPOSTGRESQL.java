package postgres;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConnectionPOSTGRESQL {

    private static final String url = "jdbc:postgresql://localhost:5432/tp18";
    private static final String user = "tp18user";
    private static final String password = "tp18user";

    public static void connecter() {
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

    public static void inserer(String nom, String email, String ville) {
        try {
            Class.forName("org.postgresql.Driver");
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();
            int result = stmt.executeUpdate("insert into clients (nom, email, ville) VALUES ('"+nom+"', '"+email+"', '"+ville+"')");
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
