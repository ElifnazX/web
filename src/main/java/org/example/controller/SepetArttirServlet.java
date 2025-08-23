package org.example.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.dao.SepetDAO;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/sepetArttir")
public class SepetArttirServlet extends HttpServlet {
    private SepetDAO sepetDAO = new SepetDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Integer kullaniciId = (Integer) session.getAttribute("kullaniciId");

        if (kullaniciId == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int kitapId = Integer.parseInt(req.getParameter("kitapId"));

        try {
            int sepetId = sepetDAO.kullaniciSepetIdGetir(kullaniciId);
            sepetDAO.sepettenKitapArttir(sepetId, kitapId);
            resp.sendRedirect("sepet");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
