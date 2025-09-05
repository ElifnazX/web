package org.example.model;


public class PaymentResult {
    private boolean success;
    private String message;
    private String providerPaymentId; // sağlayıcıdaki ödeme id'si


    public PaymentResult(boolean success, String message, String providerPaymentId) {
        this.success = success;
        this.message = message;
        this.providerPaymentId = providerPaymentId;
    }


    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public String getProviderPaymentId() { return providerPaymentId; }
}
