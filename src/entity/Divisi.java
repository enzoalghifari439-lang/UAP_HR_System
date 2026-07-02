package entity;

public class Divisi {
    private int idDivisi;
    private String namaDivisi;

    public Divisi(int idDivisi, String namaDivisi) {
        this.idDivisi = idDivisi;
        this.namaDivisi = namaDivisi;
    }
    // Getter dan Setter
    public int getIdDivisi() { return idDivisi; }
    public String getNamaDivisi() { return namaDivisi; }
}