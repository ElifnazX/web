package org.example.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import org.example.dao.KullaniciDAO;
import org.example.model.Kullanici;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private KullaniciDAO kullaniciDAO;

    @Override
    public void init() {
        kullaniciDAO = new KullaniciDAO();
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String ad = req.getParameter("ad");
        String email = req.getParameter("email");
        String sifre = req.getParameter("sifre");
        String adres = req.getParameter("adres");
        String telefon = req.getParameter("telefon");

        try {
            // Email zaten var mı kontrol
            if (kullaniciDAO.emailVarMi(email)) {
                req.setAttribute("hata", "Bu email zaten kayıtlı!");
                req.getRequestDispatcher("register.jsp").forward(req, resp);
                return;
            }

            // Şifreyi hashle
            String hashedSifre = BCrypt.hashpw(sifre, BCrypt.gensalt());

            Kullanici k = new Kullanici();
            k.setAd(ad);
            k.setEmail(email);
            k.setSifre(hashedSifre);
            k.setAdres(adres);
            k.setTelefon(telefon);

            int yeniKullaniciId = kullaniciDAO.kullaniciEkle(k);

            if (yeniKullaniciId > 0) {
                // Başarılı kayıt → login sayfasına yönlendir
                resp.sendRedirect("login.jsp");
            } else {
                req.setAttribute("hata", "Kayıt sırasında hata oluştu!");
                req.getRequestDispatcher("register.jsp").forward(req, resp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("hata", "Veritabanı hatası!");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("register.jsp").forward(req, resp);
    }
}

