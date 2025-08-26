package org.example.dao;

import org.example.model.Kitap;
import org.example.util.DatabaseConfig;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KitapDAO {

    // Yardımcı metod: yazar ekle veya ID'sini al
    private int getOrInsertYazar(Connection conn, String yazarAd) throws SQLException {
        String selectSQL = "SELECT yazar_id FROM yazar WHERE ad = ?";
        String insertSQL = "INSERT INTO yazar (ad) VALUES (?)";

        try (PreparedStatement selectStmt = conn.prepareStatement(selectSQL)) {
            selectStmt.setString(1, yazarAd);
            ResultSet rs = selectStmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("yazar_id");
            }
        }

        try (PreparedStatement insertStmt = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            insertStmt.setString(1, yazarAd);
            insertStmt.executeUpdate();
            ResultSet keys = insertStmt.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            } else {
                throw new SQLException("Yazar eklenemedi.");
            }
        }
    }

    // Yardımcı metod: kategori ekle veya ID'sini al
    private int getOrInsertKategori(Connection conn, String kategoriAd) throws SQLException {
        String selectSQL = "SELECT kategori_id FROM kategori WHERE kategori_ad = ?";
        String insertSQL = "INSERT INTO kategori (kategori_ad) VALUES (?)";

        try (PreparedStatement selectStmt = conn.prepareStatement(selectSQL)) {
            selectStmt.setString(1, kategoriAd);
            ResultSet rs = selectStmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("kategori_id");
            }
        }

        try (PreparedStatement insertStmt = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            insertStmt.setString(1, kategoriAd);
            insertStmt.executeUpdate();
            ResultSet keys = insertStmt.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            } else {
                throw new SQLException("Kategori eklenemedi.");
            }
        }
    }

    // Asıl kitap ekleme metodu
    public void kitapEkle(String kitapAdi, double fiyat, String yazarAd, String kategoriAd, String resimUrl) throws SQLException {
        String insertKitapSQL = "INSERT INTO kitap (kitap_adi, fiyat, yazar_id, kategori_id, resim_url) VALUES (?, ?, ?, ?, ?)";


        try (Connection conn = DatabaseConfig.getConnection()) {
            conn.setAutoCommit(false); // Transaction başlat

            int yazarId = getOrInsertYazar(conn, yazarAd);
            int kategoriId = getOrInsertKategori(conn, kategoriAd);

            try (PreparedStatement pstmt = conn.prepareStatement(insertKitapSQL)) {
                pstmt.setString(1, kitapAdi);
                pstmt.setDouble(2, fiyat);
                pstmt.setInt(3, yazarId);
                pstmt.setInt(4, kategoriId);
                pstmt.setString(5, resimUrl);
                pstmt.executeUpdate();
            }

            conn.commit();
            System.out.println("Kitap eklendi: " + kitapAdi);
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }



    // Kitap listeleme metodu
    public List<Kitap> kitaplariGetir() throws SQLException {

        String query = """
                SELECT k.kitap_id, k.kitap_adi, k.fiyat, y.ad AS yazar_ad, kat.kategori_ad, k.resim_url
                FROM kitap k
                JOIN yazar y ON k.yazar_id = y.yazar_id
                JOIN kategori kat ON k.kategori_id = kat.kategori_id
                """;

        List<Kitap> kitaplar = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                kitaplar.add(new Kitap(
                        rs.getInt("kitap_id"),
                        rs.getString("kitap_adi"),
                        rs.getDouble("fiyat"),
                        rs.getString("yazar_ad"),
                        rs.getString("kategori_ad"),
                        rs.getString("resim_url")
                ));
            }
        }
        return kitaplar;
    }
    // Arama
    public List<Kitap> kitapAra(String keyword, String kategori) throws SQLException {
        StringBuilder sql = new StringBuilder("""
            SELECT k.kitap_id, k.kitap_adi, k.fiyat, y.ad AS yazar_ad, 
                   kat.kategori_ad, k.resim_url
            FROM kitap k
            JOIN yazar y ON k.yazar_id = y.yazar_id
            JOIN kategori kat ON k.kategori_id = kat.kategori_id
            WHERE 1=1
        """);

        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.isBlank()) {
            sql.append(" AND (k.kitap_adi LIKE ? OR y.ad LIKE ?)");
            String like = "%" + keyword + "%";
            params.add(like);
            params.add(like);
        }
        if (kategori != null && !kategori.isBlank()) {
            sql.append(" AND kat.kategori_ad = ?");
            params.add(kategori);
        }

        List<Kitap> kitaplar = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                kitaplar.add(mapRowToKitap(rs));
            }
        }
        return kitaplar;
    }


    public List<String> kategorileriGetir() throws SQLException {
        List<String> kategoriler = new ArrayList<>();
        String sql = "SELECT kategori_ad FROM kategori ORDER BY kategori_ad";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                kategoriler.add(rs.getString("kategori_ad"));
            }
        }
        return kategoriler;
    }
    // Tekrarlanan kodu azaltmak için mapper
    private Kitap mapRowToKitap(ResultSet rs) throws SQLException {
        return new Kitap(
                rs.getInt("kitap_id"),
                rs.getString("kitap_adi"),
                rs.getDouble("fiyat"),
                rs.getString("yazar_ad"),
                rs.getString("kategori_ad"),
                rs.getString("resim_url")
        );
    }
}