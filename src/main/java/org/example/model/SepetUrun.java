package org.example.model;

public class SepetUrun {
    private int kitapId;
    private String kitapAdi;
    private int yazarId;
    private String yazarAdi;
    private int adet;
    private double fiyat;
    private double toplamFiyat;
    private String resim;

    // Getter & Setter
    public int getKitapId() { return kitapId; }
    public void setKitapId(int kitapId) { this.kitapId = kitapId; }

    public String getKitapAdi() { return kitapAdi; }
    public void setKitapAdi(String kitapAdi) { this.kitapAdi = kitapAdi; }

    public int getYazarId() { return yazarId; }
    public void setYazarId(int yazarId) { this.yazarId = yazarId; }

    public String getYazarAdi() { return yazarAdi; }
    public void setYazarAdi(String yazarAdi) { this.yazarAdi = yazarAdi; }

    public int getAdet() { return adet; }
    public void setAdet(int adet) { this.adet = adet; }

    public double getFiyat() { return fiyat; }
    public void setFiyat(double fiyat) { this.fiyat = fiyat; }

    public double getToplamFiyat() { return toplamFiyat; }
    public void setToplamFiyat(double toplamFiyat) { this.toplamFiyat = toplamFiyat; }

    public String getResim() { return resim; }
    public void setResim(String resim) { this.resim = resim; }
}
