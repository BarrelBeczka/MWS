package com.example.mws;

// Klasa modelu danych reprezentująca pojedynczy wydatek
public class Wydatek {
    private String opis;
    private double kwota;
    private String kategoria;

    public Wydatek(String opis, double kwota, String kategoria) {
        this.opis = opis;
        this.kwota = kwota;
        this.kategoria = kategoria;
    }

    public String pobierzOpis() {
        return opis;
    }

    public double pobierzKwote() {
        return kwota;
    }

    public String pobierzKategorie() {
        return kategoria;
    }
}
