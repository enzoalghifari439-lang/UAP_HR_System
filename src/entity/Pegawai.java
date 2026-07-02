package entity;

public class Pegawai {
    private int idPegawai;
    private String namaPegawai;
    private int idDivisi;
    private int idJabatan;

    public Pegawai(int idPegawai, String namaPegawai, int idDivisi, int idJabatan) {
        this.idPegawai = idPegawai;
        this.namaPegawai = namaPegawai;
        this.idDivisi = idDivisi;
        this.idJabatan = idJabatan;
    }
    // Getter dan Setter
    public int getIdPegawai() { return idPegawai; }
    public String getNamaPegawai() { return namaPegawai; }
    public int getIdDivisi() { return idDivisi; }
    public int getIdJabatan() { return idJabatan; }
}