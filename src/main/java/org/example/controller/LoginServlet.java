package org.example.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import org.example.dao.KullaniciDAO;
import org.example.model.Kullanici;
import org.example.dao.SepetDAO;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private KullaniciDAO kullaniciDAO;
    private SepetDAO sepetDAO;

    @Override
    public void init() {
        kullaniciDAO = new KullaniciDAO();
        sepetDAO = new SepetDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String sifre = req.getParameter("sifre");

        try {
            Kullanici k = kullaniciDAO.kullaniciGetirByEmail(email);

            if (k != null && BCrypt.checkpw(sifre, k.getSifre())) {
                // ✅ Giriş başarılı
                HttpSession session = req.getSession();
                session.setAttribute("kullaniciId", k.getKullaniciId());
                session.setAttribute("kullaniciAd", k.getAd());

                // Kullanıcının sepetId'sini bul veya oluştur
                Integer sepetId = sepetDAO.kullaniciSepetIdGetir(k.getKullaniciId());
                if (sepetId == null) {
                    sepetId = sepetDAO.sepetOlustur(k.getKullaniciId());
                }
                session.setAttribute("sepetId", sepetId);

                resp.sendRedirect("kitaplar"); // kitap listesi sayfasına yönlendir
            } else {
                // ❌ Hatalı giriş
                req.setAttribute("hata", "Email veya şifre hatalı.");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("hata", "Veritabanı hatası.");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // GET isteğinde login.jsp göster
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }
}

