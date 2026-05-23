package com.example.fightgearshop;

public class Proizvod {
    public String id, naziv, cijena, opis, autorId, slikaUrl;

    public Proizvod() {}

    public Proizvod(String id, String naziv, String cijena, String opis, String autorId, String slikaUrl) {
        this.id = id;
        this.naziv = naziv;
        this.cijena = cijena;
        this.opis = opis;
        this.autorId = autorId;
        this.slikaUrl = slikaUrl;
    }
}