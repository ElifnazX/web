package org.example.controller;

import org.example.dao.SepetDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/sepet-sil")
public class SepetSilServlet extends HttpServlet {

    private SepetDAO sepetDAO;

    @Override
    public void init() {
        sepetDAO = new SepetDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("kullaniciId") == null) {
            // Kullanıcı login değil → login sayfasına yönlendir
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int kitapId = Integer.parseInt(request.getParameter("kitapId"));
            int sepetId = (Integer) session.getAttribute("sepetId");

            // DAO metodunu çağır → adet azalt veya sil
            sepetDAO.sepettenKitapAzalt(sepetId, kitapId);

            // işlem başarılı → sepet sayfasına dön
            response.sendRedirect("sepet");

        } catch (SQLException e) {
            throw new ServletException("Sepetten kitap silinirken hata oluştu.", e);
        }
    }
}
