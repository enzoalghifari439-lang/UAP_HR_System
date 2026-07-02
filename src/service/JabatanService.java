package service;

import entity.Jabatan;
import repository.JabatanRepository;
import java.sql.SQLException;
import java.util.List;

public class JabatanService {
    private JabatanRepository jabatanRepository = new JabatanRepository();

    public List<Jabatan> getAllJabatan() throws SQLException {
        return jabatanRepository.getAll();
    }
}