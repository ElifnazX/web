package org.example.controller;

import com.iyzipay.Options;
import com.iyzipay.model.*;
import com.iyzipay.request.CreatePaymentRequest;
import com.iyzipay.model.Payment;
import com.iyzipay.model.PaymentCard;
import com.iyzipay.model.Buyer;
import com.iyzipay.model.Address;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // İyzico ayarları
        Options options = new Options();
        options.setApiKey("sandbox-xxx");       // kendi api key
        options.setSecretKey("sandbox-yyy");    // kendi secret key
        options.setBaseUrl("https://sandbox-api.iyzipay.com");

        // Ödeme isteği
        CreatePaymentRequest request = new CreatePaymentRequest();
        request.setLocale(Locale.TR.getValue());
        request.setConversationId("123456789");
        request.setPrice(new BigDecimal("100.0"));        // ürün toplamı
        request.setPaidPrice(new BigDecimal("100.0"));    // kupon/indirim sonrası fiyat
        request.setCurrency(Currency.TRY.name());
        request.setInstallment(1);        // tek çekim

        // Kart bilgisi (test kartı kullanılır)
        PaymentCard card = new PaymentCard();
        card.setCardHolderName(req.getParameter("adSoyad"));
        card.setCardNumber(req.getParameter("kartNo")); // 4111111111111111 test kartı
        card.setExpireMonth(req.getParameter("ay"));
        card.setExpireYear(req.getParameter("yil"));
        card.setCvc(req.getParameter("cvc"));
        card.setRegisterCard(0);
        request.setPaymentCard(card);

        // Buyer – kullanıcı bilgisi
        Buyer buyer = new Buyer();
        buyer.setId("BY789");
        buyer.setName("Elif");
        buyer.setSurname("Altınkaya");
        buyer.setEmail("test@test.com");
        buyer.setIdentityNumber("11111111111");
        buyer.setRegistrationAddress("Türkiye");
        buyer.setIp(req.getRemoteAddr());
        buyer.setCountry("Türkiye");
        request.setBuyer(buyer);

        // Adresler
        Address address = new Address();
        address.setContactName("Elif");
        address.setCity("Trabzon");
        address.setCountry("Türkiye");
        address.setAddress("KTÜ");
        request.setShippingAddress(address);
        request.setBillingAddress(address);

        // Ürün listesi
        List<BasketItem> basketItems = new ArrayList<>();
        BasketItem item = new BasketItem();
        item.setId("BI101");
        item.setName("Kitap");
        item.setCategory1("Edebiyat");
        item.setItemType(BasketItemType.PHYSICAL.name());
        item.setPrice(new BigDecimal("100.0"));
        basketItems.add(item);
        request.setBasketItems(basketItems);

        // Ödeme çağrısı
        Payment payment = Payment.create(request, options);

        if ("success".equals(payment.getStatus())) {
            // Ödeme başarılı → siparis tablosuna kaydet
            resp.sendRedirect("basarili.jsp");
        } else {
            // Hata
            req.setAttribute("error", payment.getErrorMessage());
            req.getRequestDispatcher("payment.jsp").forward(req, resp);
        }
    }
}
