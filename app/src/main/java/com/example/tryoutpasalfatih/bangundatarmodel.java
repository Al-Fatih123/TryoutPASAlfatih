package com.example.tryoutpasalfatih;

public class bangundatarmodel {
    String nama;
    String rumus;
    String dekskripsi;

    public bangundatarmodel(String nama, String rumus, String dekskripsi) {
        this.nama = nama;
        this.rumus = rumus;
        this.dekskripsi = dekskripsi;
    }

    public String getNama() {
        return nama;
    }

    public String getRumus() {
        return rumus;
    }

    public String getDekskripsi() {
        return dekskripsi;
    }
}
