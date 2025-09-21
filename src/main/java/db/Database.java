package db;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;

// Connects to the database...
public class Database {
    private static final String URL = "jdbc:mysql://localhost:3306/car_rental?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "password"; //mangler kode


    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}