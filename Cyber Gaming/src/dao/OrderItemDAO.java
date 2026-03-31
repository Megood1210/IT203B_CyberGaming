package dao;

import Utils.DBConnection;
import entity.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderItemDAO {
    public boolean insert(OrderItem item) {
        String sql = "INSERT INTO order_items(order_id, food_id, quantity, price) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getFoodId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
