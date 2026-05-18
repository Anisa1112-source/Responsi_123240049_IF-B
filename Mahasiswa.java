package model;

public class Mahasiswa {
    private int id;
    private String nama;
    private String nim;
    private String angkatan;

    public Mahasiswa() {}

    public Mahasiswa(int id, String nama, String nim, String angkatan) {
        this.id       = id;
        this.nama     = nama;
        this.nim      = nim;
        this.angkatan = angkatan;
    }

    public int getId()                   { return id; }
    public void setId(int id)            { this.id = id; }

    public String getNama()              { return nama; }
    public void setNama(String nama)     { this.nama = nama; }

    public String getNim()               { return nim; }
    public void setNim(String nim)       { this.nim = nim; }

    public String getAngkatan()                  { return angkatan; }
    public void setAngkatan(String angkatan)     { this.angkatan = angkatan; }

    @Override
    public String toString() {
        return "Mahasiswa{id=" + id + ", nama='" + nama +
               "', nim='" + nim + "', angkatan='" + angkatan + "'}";
    }
}