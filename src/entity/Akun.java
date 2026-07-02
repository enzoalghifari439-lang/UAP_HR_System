package entity;

public class Akun {
    private int idAkun;
    private String username;
    private String password;

    public Akun(int idAkun, String username, String password) {
        this.idAkun = idAkun;
        this.username = username;
        this.password = password;
    }

    public int getIdAkun() {
        return idAkun;
    }

    public void setIdAkun(int idAkun) {
        this.idAkun = idAkun;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}