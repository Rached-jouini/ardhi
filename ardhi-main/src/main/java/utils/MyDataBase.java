package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyDataBase {
    private final String url = "jdbc:mysql://localhost:3306/ardhi";
    private final String user = "root";
    private final String pws = "";

    private Connection connection;
    private static MyDataBase instance;

    private MyDataBase() {
        try {
            connection = DriverManager.getConnection(url, user, pws);
            connection.setAutoCommit(true);
            System.out.println("Connexion a la base de donnees reussie.");
        } catch (SQLException e) {
            System.out.println("Erreur de connexion a la base : " + e.getMessage());
        }
    }

    public static MyDataBase getInstance() {
        if (instance == null) {
            instance = new MyDataBase();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
