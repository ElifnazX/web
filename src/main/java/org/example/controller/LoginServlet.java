package org.example.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import org.example.dao.KullaniciDAO;
import org.example.dao.SepetDAO;
import org.example.model.Kullanici;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private KullaniciDAO kullaniciDAO;
    private SepetDAO sepetDAO;

    @Override
    public void init() {
        this.kullaniciDAO = new KullaniciDAO();
        this.sepetDAO = new SepetDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String sifre = req.getParameter("sifre");

        try {
            // Kullanıcıyı email'e göre getir
            Kullanici k = kullaniciDAO.kullaniciGetirByEmail(email);

            // Kullanıcı bulundu ve şifre doğrulandıysa
            if (k != null && BCrypt.checkpw(sifre, k.getSifre())) {

                HttpSession session = req.getSession();
                session.setAttribute("kullaniciId", k.getKullaniciId());
                session.setAttribute("kullaniciAd", k.getAd());
                session.setAttribute("kullaniciEmail", k.getEmail());

                // Kullanıcının sepetId'sini bul veya oluştur
                Integer sepetId = sepetDAO.kullaniciSepetIdGetir(k.getKullaniciId());
                if (sepetId == null) {
                    sepetId = sepetDAO.sepetOlustur(k.getKullaniciId());
                }
                session.setAttribute("sepetId", sepetId);

                // Başarılı giriş → kitaplar sayfasına yönlendir
                resp.sendRedirect("kitaplar");

            } else {
                // Hatalı giriş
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
