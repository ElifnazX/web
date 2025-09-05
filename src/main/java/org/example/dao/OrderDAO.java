package org.example.dao;
import org.example.model.Order;
import org.example.util.DatabaseConfig;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public long insertPendingOrder(Order order) throws SQLException {
    String sqlOrder = "INSERT INTO orders(user_id, total_amount, currency, status, provider_payment_id) VALUES(?,?,?,?,?)";
    try (Connection c = DatabaseConfig.getConnection();
         PreparedStatement ps = c.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS)) {
        ps.setInt(1, order.getUserId());
        ps.setDouble(2, order.getTotalAmount());
        ps.setString(3, order.getCurrency());
        ps.setString(4, "PENDING");
        ps.setString(5, order.getProviderPaymentId());
        ps.executeUpdate();
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) {
                long id = rs.getLong(1);
                order.setId(id);
                insertItems(c, id, order);
                return id;
            }
        }
    }
    throw new SQLException("Order insert failed");
}


private void insertItems(Connection c, long orderId, Order order) throws SQLException {
    String sqlItem = "INSERT INTO order_items(order_id, product_id, product_name, quantity, unit_price) VALUES(?,?,?,?,?)";
    try (PreparedStatement ps = c.prepareStatement(sqlItem)) {
        for (OrderItem it : order.getItems()) {
            ps.setLong(1, orderId);
            ps.setInt(2, it.getProductId());
            ps.setString(3, it.getProductName());
            ps.setInt(4, it.getQuantity());
            ps.setDouble(5, it.getUnitPrice());
            ps.addBatch();
        }
        ps.executeBatch();
    }
}


public void markPaid(long orderId) throws SQLException {
    try (Connection c = DatabaseConfig.getConnection();
         PreparedStatement ps = c.prepareStatement("UPDATE orders SET status='PAID' WHERE id=?")) {
        ps.setLong(1, orderId);
        ps.executeUpdate();
    }
}


public void markFailed(long orderId, String providerPaymentId) throws SQLException {
    try (Connection c = DatabaseConfig.getConnection();
         PreparedStatement ps = c.prepareStatement("UPDATE orders SET status='FAILED', provider_payment_id=? WHERE id=?")) {
        ps.setString(1, providerPaymentId);
        ps.setLong(2, orderId);
        ps.executeUpdate();
    }
}
}