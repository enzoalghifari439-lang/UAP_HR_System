package service;

import entity.Divisi;
import repository.DivisiRepository;
import java.sql.SQLException;
import java.util.List;

public class DivisiService {
    private DivisiRepository divisiRepository = new DivisiRepository();

    public List<Divisi> getAllDivisi() throws SQLException {
        // Di sini bisa ditambahkan logika validasi atau pemrosesan data lainnya sebelum dikirim ke UI
        return divisiRepository.getAll();
    }
}