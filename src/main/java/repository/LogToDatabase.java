package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class LogToDatabase {

    private static final String URL = "jdbc:oracle:thin:@127.0.0.1:1550:siip";
    private static final String USER = "PROJETDEV3";

    private static Connection connexion;

    public static Connection getConnexion() throws SQLException {
        if (connexion == null || connexion.isClosed()) {
            connexion = DriverManager.getConnection(
                    URL, USER, System.getenv("DB_PASSWORD"));
        }
        return connexion;
    }

    public static void fermerConnexion() throws SQLException {
        if (connexion != null && !connexion.isClosed()) {
            connexion.close();
        }
    }

    public static void main(String[] args) throws SQLException {
        try {
            Connection connexion = getConnexion();

            var statement = connexion.createStatement();
            var resultat = statement.executeQuery("SELECT COUNT(*) FROM COMPTE");

            if (resultat.next()) {
                System.out.println("Nombre de comptes : " + resultat.getInt(1));
            }

            resultat.close();
            statement.close();

            System.out.println("Connexion Oracle réussie !");
        } finally {
            fermerConnexion();
        }
    }
}