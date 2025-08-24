package org.example.controller;

import org.example.dao.KullaniciDAO;
import org.example.model.Kullanici;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/profil")
public class ProfilServlet extends HttpServlet {
    private KullaniciDAO kullaniciDAO;

    @Override
    public void init() {
        kullaniciDAO = new KullaniciDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("kullaniciId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int kullaniciId = (int) session.getAttribute("kullaniciId");

        try {
            // Kullanıcıyı id’ye göre DB’den getir (email değil!)
            Kullanici kullanici = kullaniciDAO.kullaniciGetirById(kullaniciId);

            if (kullanici != null) {
                req.setAttribute("kullanici", kullanici);
                req.getRequestDispatcher("profil.jsp").forward(req, resp);
            } else {
                // Kullanıcı bulunamazsa login’e yönlendir
                resp.sendRedirect("login.jsp");
            }
        } catch (SQLException e) {
            throw new ServletException("Profil bilgisi alınırken hata oluştu.", e);
        }
    }
}
