package repository;

import database.DatabaseConnection;
import entity.Pegawai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PegawaiRepository {
    public List<Pegawai> getAll() throws SQLException {
        List<Pegawai> list = new ArrayList<>();
        String sql = "SELECT * FROM pegawai";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Pegawai(rs.getInt("id_pegawai"), rs.getString("nama_pegawai"), 
                             rs.getInt("id_divisi"), rs.getInt("id_jabatan")));
            }
        }
        return list;
    }
}