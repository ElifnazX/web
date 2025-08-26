package org.example.controller;

import org.example.dao.KitapDAO;
import org.example.model.Kitap;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/kitaplar")
public class KitapServlet extends HttpServlet {
    private KitapDAO kitapDAO;

    @Override
    public void init() {
        kitapDAO = new KitapDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        String kategori = request.getParameter("kategori");

        try {
            List<Kitap> kitaplar;
            if ((keyword != null && !keyword.isEmpty()) || (kategori != null && !kategori.isEmpty())) {
                kitaplar = kitapDAO.kitapAra(keyword, kategori);
            } else {
                kitaplar = kitapDAO.kitaplariGetir();
            }

            // Kategori listesi
            List<String> kategoriler = kitapDAO.kategorileriGetir();

            request.setAttribute("kitaplar", kitaplar);
            request.setAttribute("kategoriler", kategoriler);

            // Seçilen değerleri JSP'de geri göstermek için
            request.setAttribute("selectedKeyword", keyword);
            request.setAttribute("selectedKategori", kategori);

            request.getRequestDispatcher("kitaplar.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Kitap listesi alınamadı",e);
        }
    }
}
