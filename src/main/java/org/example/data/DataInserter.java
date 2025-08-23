package org.example.data;

import org.example.dao.KitapDAO;
import java.sql.SQLException;

public class DataInserter {

    public static void main(String[] args) {
        KitapDAO dao = new KitapDAO();

        try {
            dao.kitapEkle("Bir Gülümseme Bir Gözyaşı", 150.00, "Halil Cibran", "Roman", "images\\gulumseme.jpg");

            System.out.println("Veriler başarıyla eklendi.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Veri eklerken hata oluştu.");
        }
    }
}
