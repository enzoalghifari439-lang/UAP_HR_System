package entity;

public class Jabatan {
    private int idJabatan;
    private String namaJabatan;
    private int levelJabatan;

    public Jabatan(int idJabatan, String namaJabatan, int levelJabatan) {
        this.idJabatan = idJabatan;
        this.namaJabatan = namaJabatan;
        this.levelJabatan = levelJabatan;
    }

    // Getter dan Setter
    public int getIdJabatan() { return idJabatan; }
    public String getNamaJabatan() { return namaJabatan; }
    public int getLevelJabatan() { return levelJabatan; }
}