package org.example.controller;

import org.example.dao.SepetDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/sepet-ekle")
public class SepetEkleServlet extends HttpServlet {

    private SepetDAO sepetDAO;

    @Override
    public void init() {
        sepetDAO = new SepetDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int kitapId = Integer.parseInt(request.getParameter("kitapId"));

        HttpSession session = request.getSession();
        Integer kullaniciId = (Integer) session.getAttribute("kullaniciId");
        Integer sepetId = (Integer) session.getAttribute("sepetId");

        if (kullaniciId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            if (sepetId == null) {
                sepetId = sepetDAO.kullaniciSepetIdGetir(kullaniciId);
                session.setAttribute("sepetId", sepetId);
            }
            sepetDAO.sepeteEkle(sepetId, kitapId);

            response.sendRedirect("kitaplar");
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Sepete eklerken hata oluştu.");
        }
    }
}
