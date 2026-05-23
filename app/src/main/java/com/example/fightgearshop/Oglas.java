package com.example.fightgearshop;

public class Oglas {
    private String oglasId;
    private String naslov;
    private String cijena;
    private String opis;
    private String vlasnikId; // KLJUČNO za brisanje


    public Oglas() {}

    public Oglas(String oglasId, String naslov, String cijena, String opis, String vlasnikId) {
        this.oglasId = oglasId;
        this.naslov = naslov;
        this.cijena = cijena;
        this.opis = opis;
        this.vlasnikId = vlasnikId;
    }


    public String getOglasId() { return oglasId; }
    public String getNaslov() { return naslov; }
    public String getCijena() { return cijena; }
    public String getOpis() { return opis; }
    public String getVlasnikId() { return vlasnikId; }
}