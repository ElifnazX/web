package org.example.model;


import java.util.ArrayList;
import java.util.List;


public class Order {
    private long id; // DB kimliği
    private Integer userId; // oturumdaki kullanıcı
    private List<OrderItem> items = new ArrayList<>();
    private double totalAmount;
    private String currency = "TRY";
    private String status; // PENDING/PAID/FAILED
    private String providerPaymentId; // Ödeme sağlayıcısı tarafındaki id/token


    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getProviderPaymentId() { return providerPaymentId; }
    public void setProviderPaymentId(String providerPaymentId) { this.providerPaymentId = providerPaymentId; }
}
