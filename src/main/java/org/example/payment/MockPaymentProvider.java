package org.example.payment;


import org.example.model.Order;
import org.example.model.PaymentResult;


import java.util.UUID;


public class MockPaymentProvider implements PaymentProvider {
    @Override
    public PaymentResult startPayment(Order order, String returnUrl, String callbackUrl) {
// Gerçek sağlayıcı yok: Sahte bir ödeme id üretip başarılı dönüyoruz.
        String fakeId = "MOCK-" + UUID.randomUUID();
        return new PaymentResult(true, "Mock payment approved", fakeId);
    }
}