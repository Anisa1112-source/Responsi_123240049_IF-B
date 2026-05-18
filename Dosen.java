package model;

public class Dosen {
    private int id;
    private String nama;
    private String nidn;

    public Dosen() {}

    public Dosen(int id, String nama, String nidn) {
        this.id   = id;
        this.nama = nama;
        this.nidn = nidn;
    }

    public int getId()               { return id; }
    public void setId(int id)        { this.id = id; }

    public String getNama()          { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getNidn()          { return nidn; }
    public void setNidn(String nidn) { this.nidn = nidn; }

    @Override
    public String toString() {
        return "Dosen{id=" + id + ", nama='" + nama + "', nidn='" + nidn + "'}";
    }
}
