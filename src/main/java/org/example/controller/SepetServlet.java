package org.example.controller;

import org.example.dao.SepetDAO;
import org.example.model.SepetUrun;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/sepet")
public class SepetServlet extends HttpServlet {
    private SepetDAO sepetDAO;

    @Override
    public void init() {
        sepetDAO = new SepetDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("kullaniciId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int sepetId = (Integer) session.getAttribute("sepetId");

        try {
            List<SepetUrun> urunler = sepetDAO.sepetiListele(sepetId);
            request.setAttribute("urunler", urunler);
            request.getRequestDispatcher("sepet.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Sepet yüklenemedi.");
        }
    }
}
