package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Sesuaikan URL, USER, dan PASSWORD dengan konfigurasi database XAMPP/MySQL kamu
    private static final String URL = "jdbc:mysql://localhost:3306/hr_management";
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; 

    public static Connection getConnection() throws SQLException {
        // Exception handling tingkat dasar dilempar ke pemanggil (Repository)
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}