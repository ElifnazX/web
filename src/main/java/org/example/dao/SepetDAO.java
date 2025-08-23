//package org.example.dao;
//
//import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;
//import org.example.model.SepetUrun;
//import org.example.util.DatabaseConfig;
//
//public class SepetDAO {
//
//    private Connection getConnection() throws SQLException {
//        return DatabaseConfig.getConnection();
//    }
//
//    // ✅ Yeni sepet oluştur
//    public int sepetOlustur(int kullaniciId) throws SQLException {
//        String sql = "INSERT INTO sepet (kullanici_id) VALUES (?)";
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
//            ps.setInt(1, kullaniciId);
//            ps.executeUpdate();
//            try (ResultSet rs = ps.getGeneratedKeys()) {
//                if (rs.next()) return rs.getInt(1);
//            }
//        }
//        return -1;
//    }
//
//    // ✅ Sepete kitap ekle (adet = 1 varsayılan)
//    public void kitapEkle(int sepetId, int kitapId) throws SQLException {
//        String sql = "INSERT INTO sepet_urun (sepet_id, kitap_id, adet) VALUES (?, ?, 1)";
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, sepetId);
//            ps.setInt(2, kitapId);
//            ps.executeUpdate();
//        }
//    }
//
//    // ✅ Sepetteki ürünleri getir
//    public List<SepetUrun> sepetiListele(int sepetId) throws SQLException {
//        List<SepetUrun> urunler = new ArrayList<>();
//        String sql = """
//            SELECT su.sepet_urun_id, su.adet,
//                   k.kitap_id, k.kitap_adi, k.fiyat, k.resim_url,
//                   y.yazar_id, y.ad AS yazar_ad,
//                   kat.kategori_ad
//            FROM sepet_urun su
//            JOIN kitap k ON su.kitap_id = k.kitap_id
//            JOIN yazar y ON k.yazar_id = y.yazar_id
//            JOIN kategori kat ON k.kategori_id = kat.kategori_id
//            WHERE su.sepet_id = ?
//        """;
//
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, sepetId);
//            try (ResultSet rs = ps.executeQuery()) {
//                while (rs.next()) {
//                    SepetUrun u = new SepetUrun();
//                    u.setKitapId(rs.getInt("kitap_id"));
//                    u.setKitapAdi(rs.getString("kitap_adi"));
//                    u.setYazarId(rs.getInt("yazar_id"));
//                    u.setYazarAdi(rs.getString("yazar_ad"));
//                    u.setAdet(rs.getInt("adet"));
//                    u.setFiyat(rs.getDouble("fiyat"));
//                    u.setToplamFiyat(u.getFiyat() * u.getAdet());
//                    u.setResim(rs.getString("resim_url"));
//                    urunler.add(u);
//                }
//            }
//        }
//        return urunler;
//    }
//
//    // ✅ Sepetten kitap sil
//    public void sepettenKitapSil(int sepetUrunId) throws SQLException {
//        String sql = "DELETE FROM sepet_urun WHERE sepet_urun_id = ?";
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, sepetUrunId);
//            ps.executeUpdate();
//        }
//    }
//
//    // ✅ Sepeti boşalt
//    public void sepetiBosalt(int sepetId) throws SQLException {
//        String sql = "DELETE FROM sepet_urun WHERE sepet_id = ?";
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, sepetId);
//            ps.executeUpdate();
//        }
//    }
//
//    // ✅ Kullanıcının sepet_id'sini getir (yoksa oluştur)
//    public int kullaniciSepetIdGetir(int kullaniciId) throws SQLException {
//        String sql = "SELECT sepet_id FROM sepet WHERE kullanici_id = ?";
//        try (Connection conn = DatabaseConfig.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, kullaniciId);
//            try (ResultSet rs = ps.executeQuery()) {
//                if (rs.next()) {
//                    return rs.getInt("sepet_id");
//                } else {
//                    return sepetOlustur(kullaniciId);
//                }
//            }
//        }
//    }
//
//    // ✅ Sepetteki ürünün adedini arttır
//    public void sepettenKitapArttir(int sepetId, int kitapId) throws SQLException {
//        String sql = "UPDATE sepet_urun SET adet = adet + 1 WHERE sepet_id = ? AND kitap_id = ?";
//        try (Connection conn = getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ps.setInt(1, sepetId);
//            ps.setInt(2, kitapId);
//            ps.executeUpdate();
//        }
//    }
//
//    public void sepettenKitapAzalt(int sepetId, int kitapId) throws SQLException {
//        String selectSql = "SELECT adet FROM sepet_urun WHERE sepet_id = ? AND kitap_id = ?";
//        String updateSql = "UPDATE sepet_urun SET adet = adet - 1 WHERE sepet_id = ? AND kitap_id = ?";
//        String deleteSql = "DELETE FROM sepet_urun WHERE sepet_id = ? AND kitap_id = ?";
//
//        try (Connection conn = getConnection();
//             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {
//
//            psSelect.setInt(1, sepetId);
//            psSelect.setInt(2, kitapId);
//
//            ResultSet rs = psSelect.executeQuery();
//            if (rs.next()) {
//                int adet = rs.getInt("adet");
//
//                if (adet > 1) {
//                    try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
//                        psUpdate.setInt(1, sepetId);
//                        psUpdate.setInt(2, kitapId);
//                        psUpdate.executeUpdate();
//                    }
//                } else {
//                    try (PreparedStatement psDelete = conn.prepareStatement(deleteSql)) {
//                        psDelete.setInt(1, sepetId);
//                        psDelete.setInt(2, kitapId);
//                        psDelete.executeUpdate();
//                    }
//                }
//            }
//        }
//    }
//
//}


package org.example.dao;

import org.example.model.SepetUrun;
import org.example.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SepetDAO {

    private Connection getConnection() throws SQLException {
        return DatabaseConfig.getConnection();
    }

    // ✅ Kullanıcı için sepet oluştur
    public int sepetOlustur(int kullaniciId) throws SQLException {
        String sql = "INSERT INTO sepet (kullanici_id) VALUES (?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, kullaniciId);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        }
        return -1;
    }

    // ✅ Kullanıcının sepet_id'sini getir (yoksa oluştur)
    public int kullaniciSepetIdGetir(int kullaniciId) throws SQLException {
        String sql = "SELECT sepet_id FROM sepet WHERE kullanici_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kullaniciId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("sepet_id");
                } else {
                    return sepetOlustur(kullaniciId);
                }
            }
        }
    }

    // ✅ Sepete kitap ekle (adet varsa +1, yoksa yeni satır ekle)
    public void sepeteEkle(int sepetId, int kitapId) throws SQLException {
        String selectSql = "SELECT adet FROM sepet_urun WHERE sepet_id = ? AND kitap_id = ?";
        String insertSql = "INSERT INTO sepet_urun(sepet_id, kitap_id, adet) VALUES (?, ?, 1)";
        String updateSql = "UPDATE sepet_urun SET adet = adet + 1 WHERE sepet_id = ? AND kitap_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {
            psSelect.setInt(1, sepetId);
            psSelect.setInt(2, kitapId);
            ResultSet rs = psSelect.executeQuery();

            if (rs.next()) {
                try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                    psUpdate.setInt(1, sepetId);
                    psUpdate.setInt(2, kitapId);
                    psUpdate.executeUpdate();
                }
            } else {
                try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
                    psInsert.setInt(1, sepetId);
                    psInsert.setInt(2, kitapId);
                    psInsert.executeUpdate();
                }
            }
        }
    }

    // ✅ Sepetten kitap sil (tamamen kaldır)
    public void sepettenKitapSil(int sepetId, int kitapId) throws SQLException {
        String sql = "DELETE FROM sepet_urun WHERE sepet_id = ? AND kitap_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sepetId);
            ps.setInt(2, kitapId);
            ps.executeUpdate();
        }
    }

    // ✅ Sepeti tamamen boşalt
    public void sepetiBosalt(int sepetId) throws SQLException {
        String sql = "DELETE FROM sepet_urun WHERE sepet_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sepetId);
            ps.executeUpdate();
        }
    }

    // ✅ Sepetteki ürünleri listele
    public List<SepetUrun> sepetiListele(int sepetId) throws SQLException {
        List<SepetUrun> urunler = new ArrayList<>();
        String sql = """
            SELECT su.adet,
                   k.kitap_id, k.kitap_adi, k.fiyat, k.resim_url,
                   y.yazar_id, y.ad AS yazar_ad
            FROM sepet_urun su
            JOIN kitap k ON su.kitap_id = k.kitap_id
            JOIN yazar y ON k.yazar_id = y.yazar_id
            WHERE su.sepet_id = ?
        """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sepetId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SepetUrun u = new SepetUrun();
                    u.setKitapId(rs.getInt("kitap_id"));
                    u.setKitapAdi(rs.getString("kitap_adi"));
                    u.setYazarId(rs.getInt("yazar_id"));
                    u.setYazarAdi(rs.getString("yazar_ad"));
                    u.setAdet(rs.getInt("adet"));
                    u.setFiyat(rs.getDouble("fiyat"));
                    u.setToplamFiyat(u.getFiyat() * u.getAdet());
                    u.setResim(rs.getString("resim_url"));
                    urunler.add(u);
                }
            }
        }
        return urunler;
    }

    // ✅ Sepetteki ürünün adedini arttır
    public void sepettenKitapArttir(int sepetId, int kitapId) throws SQLException {
        String sql = "UPDATE sepet_urun SET adet = adet + 1 WHERE sepet_id = ? AND kitap_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sepetId);
            ps.setInt(2, kitapId);
            ps.executeUpdate();
        }
    }

    // ✅ Sepetteki ürünün adedini azalt (1 ise tamamen sil)
    public void sepettenKitapAzalt(int sepetId, int kitapId) throws SQLException {
        String selectSql = "SELECT adet FROM sepet_urun WHERE sepet_id = ? AND kitap_id = ?";
        String updateSql = "UPDATE sepet_urun SET adet = adet - 1 WHERE sepet_id = ? AND kitap_id = ?";
        String deleteSql = "DELETE FROM sepet_urun WHERE sepet_id = ? AND kitap_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {
            psSelect.setInt(1, sepetId);
            psSelect.setInt(2, kitapId);
            ResultSet rs = psSelect.executeQuery();

            if (rs.next()) {
                int adet = rs.getInt("adet");
                if (adet > 1) {
                    try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                        psUpdate.setInt(1, sepetId);
                        psUpdate.setInt(2, kitapId);
                        psUpdate.executeUpdate();
                    }
                } else {
                    try (PreparedStatement psDelete = conn.prepareStatement(deleteSql)) {
                        psDelete.setInt(1, sepetId);
                        psDelete.setInt(2, kitapId);
                        psDelete.executeUpdate();
                    }
                }
            }
        }
    }
}
