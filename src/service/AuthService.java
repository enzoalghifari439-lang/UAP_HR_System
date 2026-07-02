package service;

import entity.Akun;
import repository.AkunRepository;
import java.sql.SQLException;

public class AuthService {
    private AkunRepository akunRepository;

    public AuthService() {
        this.akunRepository = new AkunRepository();
    }

    public boolean login(String username, String password) throws SQLException {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Username dan Password tidak boleh kosong!");
        }

        Akun akun = akunRepository.findByUsername(username);
        
        return (akun != null && akun.getPassword().equals(password));
    }
}