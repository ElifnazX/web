package org.example.payment;


import org.example.model.Order;
import org.example.model.PaymentResult;

// iyzico SDK importları (pom.xml eklediyseniz aktif olur)
import com.iyzipay.Options;
import com.iyzipay.model.CheckoutFormInitialize;
import com.iyzipay.model.Locale;
import com.iyzipay.model.PaymentGroup;
import com.iyzipay.model.Currency;
import com.iyzipay.request.CreateCheckoutFormInitializeRequest;


public class IyzipayPaymentProvider implements PaymentProvider {
    private final Options options;


    public IyzipayPaymentProvider(String apiKey, String secretKey, String baseUrl) {
        options = new Options();
        options.setApiKey(apiKey);
        options.setSecretKey(secretKey);
        options.setBaseUrl(baseUrl); // https://api.iyzipay.com veya sandbox
    }


    @Override
    public PaymentResult startPayment(Order order, String returnUrl, String callbackUrl) throws Exception {
        CreateCheckoutFormInitializeRequest request = new CreateCheckoutFormInitializeRequest();
        request.setLocale(Locale.TR.getValue());
        request.setPrice(String.format("%.2f", order.getTotalAmount()));
        request.setPaidPrice(String.format("%.2f", order.getTotalAmount()));
        request.setCurrency(Currency.TRY.name());
        request.setPaymentGroup(PaymentGroup.PRODUCT.name());
        request.setCallbackUrl(callbackUrl); // sunucuya bildirim
        request.s