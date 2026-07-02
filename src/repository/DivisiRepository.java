package repository;

import database.DatabaseConnection;
import entity.Divisi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DivisiRepository {
    public List<Divisi> getAll() throws SQLException {
        List<Divisi> list = new ArrayList<>();
        String sql = "SELECT * FROM divisi";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Divisi(rs.getInt("id_divisi"), rs.getString("nama_divisi")));
            }
        }
        return list;
    }
    // Tambahkan method insert, update, delete di sini nanti
}