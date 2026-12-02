package org.example.aset;

public class Namanya {
    private String gambarKarakter;
    private String gambarLokasi;

    public void setGambarKarakter(String g) { gambarKarakter = g; }
    public void setGambarLokasi(String g)   { gambarLokasi = g; }
    public String getGambarKarakter() { return gambarKarakter; }
    public String getGambarLokasi()   { return gambarLokasi; }
    private final String nama;

    public Namanya(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }
}