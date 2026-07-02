package service;

import entity.Akun;
import repository.AkunRepository;
import java.sql.SQLException;

public class AuthService {
    private AkunRepository akunRepository;

    public AuthService() {
        this.akunRepository = new AkunRepository();
    }

    // Method ini mengembalikan nilai boolean (true jika sukses, false jika gagal)
    public boolean login(String username, String password) throws SQLException {
        // Aturan praktikum: Setiap input wajib divalidasi
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Username dan Password tidak boleh kosong!");
        }

        Akun akun = akunRepository.findByUsername(username);
        
        // Validasi: Apakah akun ada dan apakah passwordnya cocok?
        if (akun != null && akun.getPassword().equals(password)) {
            return true; // Login berhasil
        }
        
        return false; // Login gagal (password salah atau username tidak ada)
    }
}