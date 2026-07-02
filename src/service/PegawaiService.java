package service;

import entity.Pegawai;
import repository.PegawaiRepository;
import java.sql.SQLException;
import java.util.List;

public class PegawaiService {
    private PegawaiRepository pegawaiRepository = new PegawaiRepository();

    public List<Pegawai> getAllPegawai() throws SQLException {
        return pegawaiRepository.getAll();
    }
}