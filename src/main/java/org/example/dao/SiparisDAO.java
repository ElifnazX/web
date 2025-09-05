package org.example.dao;

import org.example.model.SepetUrun;
import org.example.util.DatabaseConfig;
import java.sql.*;
import java.util.List;

public class SiparisDAO {
    private Connection getConnection() throws SQLException {
        return DatabaseConfig.getConnection();
    }

    public int siparisKaydet(int kullaniciId, List<SepetUrun> urunler, double toplamTutar) throws SQLException {
        String siparisSql = "INSERT INTO siparis (kullanici_id, toplam_tutar, durum) VALUES (?, ?, 'Ödendi')";
        String urunSql = "INSERT INTO siparis_urun (siparis_id, kitap_id, adet, fiyat) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);

            int siparisId = -1;
            try (PreparedStatement ps = conn.prepareStatement(siparisSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, kullaniciId);
                ps.setDouble(2, toplamTutar);
                ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) siparisId = rs.getInt(1);
            }

            try (PreparedStatement ps = conn.prepareStatement(urunSql)) {
                for (SepetUrun u : urunler) {
                    ps.setInt(1, siparisId);
                    ps.setInt(2, u.getKitapId());
                    ps.setInt(3, u.getAdet());
                    ps.setDouble(4, u.getFiyat());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            conn.commit();
            return siparisId;
        }
    }
}

