package org.example.dao;

import org.example.model.Kullanici;
import org.example.util.DatabaseConfig;

import java.sql.*;

public class KullaniciDAO {

        public Kullanici girisYap(String email, String sifre) throws SQLException {
            String sql = "SELECT * FROM kullanici WHERE email = ? AND sifre = ?";
            try (Connection c = DatabaseConfig.getConnection();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, email);
                ps.setString(2, sifre); // Hash kontrolü yapılmalı
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Kullanici k = new Kullanici();
                        k.setKullaniciId(rs.getInt("kullanici_id")); // ✅ düzeltildi
                        k.setAd(rs.getString("ad"));
                        k.setEmail(rs.getString("email"));
                        k.setSifre(rs.getString("sifre"));
                        k.setAdres(rs.getString("adres"));
                        k.setTelefon(rs.getString("telefon"));
                        return k;
                    }
                }
            }
            return null;
        }


    public boolean emailVarMi(String email) throws SQLException {
        String sql = "SELECT 1 FROM kullanici WHERE email = ?";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }


    public int kullaniciEkle(Kullanici k) throws SQLException {
        String sql = "INSERT INTO kullanici (ad, email, sifre, adres, telefon) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, k.getAd());
            ps.setString(2, k.getEmail());
            ps.setString(3, k.getSifre());   // HASH beklenir
            ps.setString(4, k.getAdres());
            ps.setString(5, k.getTelefon());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
        }
        return -1;
    }
    public Kullanici kullaniciGetirByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM kullanici WHERE email = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Kullanici k = new Kullanici();
                    k.setKullaniciId(rs.getInt("kullanici_id"));
                    k.setAd(rs.getString("ad"));
                    k.setEmail(rs.getString("email"));
                    k.setSifre(rs.getString("sifre")); // Hash burada
                    k.setAdres(rs.getString("adres"));
                    k.setTelefon(rs.getString("telefon"));
                    return k;
                }
            }
        }

        return null;
    }
    public Kullanici kullaniciGetirById(int id) throws SQLException {
        String sql = "SELECT * FROM kullanici WHERE kullanici_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Kullanici k = new Kullanici();
                    k.setKullaniciId(rs.getInt("kullanici_id"));
                    k.setAd(rs.getString("ad"));
                    k.setEmail(rs.getString("email"));
                    k.setSifre(rs.getString("sifre"));
                    k.setAdres(rs.getString("adres"));
                    k.setTelefon(rs.getString("telefon"));
                    return k;
                }
            }
        }
        return null;
    }


}