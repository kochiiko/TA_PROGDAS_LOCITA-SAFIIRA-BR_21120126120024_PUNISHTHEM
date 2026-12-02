package org.example.aset;

import javafx.scene.layout.Pane;

public abstract class Senjata {
    private final String nama;
    private final int damage;
    private final String gambar;   // path ikon

    public Senjata(String nama, int damage, String gambar) {
        this.nama = nama;
        this.damage = damage;
        this.gambar = gambar;
    }

    // tiap senjata punya efek visual sendiri (polymorphism)
    public abstract void efek(Pane layar, double x, double y);

    public String getNama() { return nama; }
    public int getDamage() { return damage; }
    public String getGambar() { return gambar; }
}