package repository;

import database.DatabaseConnection;
import entity.Akun;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AkunRepository {
    
    // Method ini akan mencari data akun berdasarkan username yang diketik
    public Akun findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM akun WHERE username = ?";
        
        // Menggunakan try-with-resources agar koneksi database tertutup otomatis
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            
            // Jika username ditemukan di database, bungkus datanya ke dalam objek Akun
            if (rs.next()) {
                return new Akun(
                    rs.getInt("id_akun"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }
        }
        return null; // Jika username tidak ditemukan
    }
}