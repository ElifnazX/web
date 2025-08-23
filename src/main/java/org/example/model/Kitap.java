package org.example.model;

public class Kitap {
    private int kitapId;
    private String kitapAdi;
    private double fiyat;
    private String yazarAd;
    private String kategori;
    private String resimUrl;

    public Kitap() {}

    public Kitap(int kitapId, String kitapAdi, double fiyat, String yazarAd, String kategori, String resimUrl) {
        this.kitapId = kitapId;
        this.kitapAdi = kitapAdi;
        this.fiyat = fiyat;
        this.yazarAd = yazarAd;
        this.kategori = kategori;
        this.resimUrl = resimUrl;
    }

    public int getKitapId() { return kitapId; }
    public void setKitapId(int kitapId) { this.kitapId = kitapId; }

    public String getKitapAdi() { return kitapAdi; }
    public void setKitapAdi(String kitapAdi) { this.kitapAdi = kitapAdi; }

    public double getFiyat() { return fiyat; }
    public void setFiyat(double fiyat) { this.fiyat = fiyat; }

    public String getYazarAd() { return yazarAd; }
    public void setYazarAd(String yazarAd) { this.yazarAd = yazarAd; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public String getResimUrl() { return resimUrl; }
    public void setResimUrl(String resimUrl) { this.resimUrl = resimUrl; }
}
