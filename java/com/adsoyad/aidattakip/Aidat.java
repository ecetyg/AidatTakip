package com.adsoyad.aidattakip;

public class Aidat {
    private int id;
    private String adSoyad;
    private int daireNo;
    private String ay;
    private double tutar;

    public Aidat(int id, String adSoyad, int daireNo, String ay, double tutar) {
        this.id = id;
        this.adSoyad = adSoyad;
        this.daireNo = daireNo;
        this.ay = ay;
        this.tutar = tutar;
    }

    public int getId() { return id; }
    public String getAdSoyad() { return adSoyad; }
    public int getDaireNo() { return daireNo; }
    public String getAy() { return ay; }
    public double getTutar() { return tutar; }
}