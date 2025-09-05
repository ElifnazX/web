package org.example.payment;


import org.example.model.Order;
import org.example.model.PaymentResult;


public interface PaymentProvider {
    PaymentResult startPayment(Order order, String returnUrl, String callbackUrl) throws Exception;
// returnUrl: ödeme sonrası kullanıcının yönlendirileceği sayfa (success/fail)
// callbackUrl: sağlayıcının sunucunuza POST ettiği bildirim (webhook)
}
