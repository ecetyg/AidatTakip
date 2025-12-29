package com.adsoyad.aidattakip;

public class DaireModel {
    private int daireNo;
    private String adSoyad;
    private int borcMiktari;
    private String borcDetayi;

    public DaireModel(int daireNo, String adSoyad, int borcMiktari) {
        this.daireNo = daireNo;
        this.adSoyad = adSoyad;
        this.borcMiktari = borcMiktari;
        this.borcDetayi = "";
    }

    public int getDaireNo() { return daireNo; }
    public String getAdSoyad() { return adSoyad; }
    public void setAdSoyad(String adSoyad) { this.adSoyad = adSoyad; }
    public int getBorcMiktari() { return borcMiktari; }
    public void setBorcMiktari(int borcMiktari) { this.borcMiktari = borcMiktari; }
    public String getBorcDetayi() { return borcDetayi; }
    public void setBorcDetayi(String borcDetayi) { this.borcDetayi = borcDetayi; }
}