package org.example.controller;

import com.iyzipay.Options;
import com.iyzipay.model.*;
import com.iyzipay.request.CreatePaymentRequest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.example.dao.SepetDAO;
import org.example.dao.PaymentDAO;
import org.example.model.SepetUrun;

@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("kullaniciId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        int kullaniciId = (Integer) session.getAttribute("kullaniciId");
        int sepetId = (Integer) session.getAttribute("sepetId");

        // Sepeti DB’den al
        SepetDAO sepetDAO = new SepetDAO();
        List<SepetUrun> sepetUrunleri;
        try {
            sepetUrunleri = sepetDAO.sepetiListele(sepetId);
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Sepet yüklenemedi.");
            return;
        }

        // İyzico ayarları
        Options options = new Options();
        options.setApiKey("sandbox-U12XYXSxJG4ATwF8k0FcKDVX62v7M3U1");    // kendi key
        options.setSecretKey("sandbox-eNsiD785xpODPy9RYPTqFzIFmjN2z44B"); // kendi secret
        options.setBaseUrl("https://sandbox-api.iyzipay.com");

        // Ödeme isteği
        CreatePaymentRequest request = new CreatePaymentRequest();
        request.setLocale(Locale.TR.getValue());
        request.setConversationId("123456789");

        BigDecimal toplamTutar = BigDecimal.ZERO;
        List<BasketItem> basketItems = new ArrayList<>();
        for (SepetUrun u : sepetUrunleri) {
            BasketItem item = new BasketItem();
            item.setId(String.valueOf(u.getKitapId()));
            item.setName(u.getKitapAdi());
            item.setCategory1("Kitap");
            item.setItemType(BasketItemType.PHYSICAL.name());
            item.setPrice(BigDecimal.valueOf(u.getToplamFiyat()));

            toplamTutar = toplamTutar.add(BigDecimal.valueOf(u.getToplamFiyat()));
            basketItems.add(item);
        }

        request.setPrice(toplamTutar);
        request.setPaidPrice(toplamTutar);
        request.setCurrency(Currency.TRY.name());
        request.setInstallment(1);
        request.setBasketItems(basketItems);

        // Kart bilgisi
        PaymentCard card = new PaymentCard();
        card.setCardHolderName(req.getParameter("adSoyad"));
        card.setCardNumber(req.getParameter("kartNo"));
        card.setExpireMonth(req.getParameter("ay"));
        card.setExpireYear(req.getParameter("yil"));
        card.setCvc(req.getParameter("cvc"));
        card.setRegisterCard(0);
        request.setPaymentCard(card);

        // Kullanıcı bilgisi
        String ad = (String) session.getAttribute("kullaniciAd");
        String soyad = (String) session.getAttribute("kullaniciSoyad");
        String email = (String) session.getAttribute("kullaniciEmail");

        Buyer buyer = new Buyer();
        buyer.setId(String.valueOf(kullaniciId));
        buyer.setName(ad);
        buyer.setSurname(soyad);
        buyer.setEmail(email);
        buyer.setIdentityNumber("11111111111");
        buyer.setIp(req.getRemoteAddr());
        buyer.setRegistrationAddress("Türkiye");
        buyer.setCountry("Türkiye");
        request.setBuyer(buyer);

        // Adresler
        Address address = new Address();
        address.setContactName(ad + " " + soyad);
        address.setCity("Trabzon");
        address.setCountry("Türkiye");
        address.setAddress("KTÜ");
        request.setShippingAddress(address);
        request.setBillingAddress(address);

        // Ödeme çağrısı
        Payment payment = Payment.create(request, options);

        if ("success".equals(payment.getStatus())) {
            try {
                PaymentDAO paymentDAO = new PaymentDAO();
                paymentDAO.siparisKaydet(kullaniciId, sepetUrunleri, toplamTutar);
                resp.sendRedirect("basarili.jsp");
            } catch (SQLException e) {
                e.printStackTrace();
                req.setAttribute("error", "Sipariş kaydedilirken hata oluştu.");
                req.getRequestDispatcher("payment.jsp").forward(req, resp);
            }
        } else {
            req.setAttribute("error", payment.getErrorMessage());
            req.getRequestDispatcher("payment.jsp").forward(req, resp);
        }
    }
}
