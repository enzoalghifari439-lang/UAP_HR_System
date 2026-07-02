package utils;

import entity.Pegawai;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvExporter {
    public static void exportPegawaiToCsv(List<Pegawai> data, String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.append("ID,Nama,ID_Divisi,ID_Jabatan\n");
            for (Pegawai p : data) {
                writer.append(p.getIdPegawai() + "," + p.getNamaPegawai() + "," + 
                              p.getIdDivisi() + "," + p.getIdJabatan() + "\n");
            }
        }
    }
}