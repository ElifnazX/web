package org.example.model;
public class Kullanici {
    private int kullaniciId;
    private String ad;
    private String email;
    private String sifre; // hashlenmiş şifre
    private String adres;
    private String telefon;
    public Kullanici() {}

    public Kullanici(int kullaniciId, String ad, String email, String sifre, String adres, String telefon) {
        this.kullaniciId = kullaniciId;
        this.ad = ad;
        this.email = email;
        this.sifre = sifre;
        this.adres = adres;
        this.telefon = telefon;
    }
    public int getKullaniciId() { return kullaniciId; }
    public void setKullaniciId(int kullaniciId) { this.kullaniciId = kullaniciId; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSifre() { return sifre; }
    public void setSifre(String sifre) { this.sifre = sifre; }

    public String getAdres() { return adres; }
    public void setAdres(String adres) { this.adres = adres; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
}














