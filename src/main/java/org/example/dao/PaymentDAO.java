package org.example.dao;

import org.example.data.DataInserter;
import org.example.model.SepetUrun;
import org.example.util.DatabaseConfig;

import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

public class PaymentDAO {

    public void siparisKaydet(int kullaniciId, List<SepetUrun> urunler, BigDecimal toplamTutar) throws SQLException {
        try (Connection conn = DatabaseConfig.getConnection()) { // ✅ DataInserter yerine DatabaseConfig
            conn.setAutoCommit(false);

            // 1. siparis tablosuna ekle
            String sqlSiparis = "INSERT INTO siparis (kullanici_id, toplam_tutar, tarih, durum) VALUES (?, ?, NOW(), ?)";
            PreparedStatement ps = conn.prepareStatement(sqlSiparis, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, kullaniciId);
            ps.setBigDecimal(2, toplamTutar);
            ps.setString(3, "Ödeme Alındı");
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int siparisId = 0;
            if (rs.next()) {
                siparisId = rs.getInt(1);
            }

            // 2. siparis_urun tablosuna ekle
            String sqlUrun = "INSERT INTO siparis_urun (siparis_id, kitap_id, adet, fiyat) VALUES (?, ?, ?, ?)";
            PreparedStatement psUrun = conn.prepareStatement(sqlUrun);

            for (SepetUrun u : urunler) {
                psUrun.setInt(1, siparisId);
                psUrun.setInt(2, u.getKitapId());
                psUrun.setInt(3, u.getAdet());
                psUrun.setBigDecimal(4, BigDecimal.valueOf(u.getFiyat()));
                psUrun.addBatch();
            }
            psUrun.executeBatch();

            conn.commit();
        }
    }
}
