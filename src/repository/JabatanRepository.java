package repository;

import database.DatabaseConnection;
import entity.Jabatan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JabatanRepository {
    public List<Jabatan> getAll() throws SQLException {
        List<Jabatan> list = new ArrayList<>();
        String sql = "SELECT * FROM jabatan";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Jabatan(rs.getInt("id_jabatan"), rs.getString("nama_jabatan"), rs.getInt("level_jabatan")));
            }
        }
        return list;
    }
}