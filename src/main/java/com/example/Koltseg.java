package com.example;

import java.time.LocalDate;

public class Koltseg {
    Integer id;
    String chefname;
    LocalDate datum;
    String kategoria;
    Double osszeg;
    String megjegyzes;

    public Koltseg(Integer id, String chefname, LocalDate datum, String kategoria, Double osszeg, String megjegyzes) {
        this.id = id;
        this.chefname = chefname;
        this.datum = datum;
        this.kategoria = kategoria;
        this.osszeg = osszeg;
        this.megjegyzes = megjegyzes;
    }

    public Koltseg() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getChefname() {
        return chefname;
    }

    public void setChefname(String chefname) {
        this.chefname = chefname;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public String getKategoria() {
        return kategoria;
    }

    public void setKategoria(String kategoria) {
        this.kategoria = kategoria;
    }

    public Double getOsszeg() {
        return osszeg;
    }

    public void setOsszeg(Double osszeg) {
        this.osszeg = osszeg;
    }

    public String getMegjegyzes() {
        return megjegyzes;
    }

    public void setMegjegyzes(String megjegyzes) {
        this.megjegyzes = megjegyzes;
    }
}