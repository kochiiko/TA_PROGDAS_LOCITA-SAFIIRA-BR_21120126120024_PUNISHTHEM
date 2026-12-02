package org.example.aset;

import javafx.scene.layout.Pane;

public abstract class Senjata {
    private final String nama;
    private final int damage;
    private final String gambarUtuh;
    private final String gambarHancur;

    public Senjata(String nama, int damage, String gambarUtuh, String gambarHancur) {
        this.nama = nama;
        this.damage = damage;
        this.gambarUtuh = gambarUtuh;
        this.gambarHancur = gambarHancur;
    }

    public abstract void efek(Pane layar, double x, double y);

    public String getNama() { return nama; }
    public int getDamage() { return damage; }
    public String getGambarUtuh() { return gambarUtuh; }
    public String getGambarHancur() { return gambarHancur; }
}