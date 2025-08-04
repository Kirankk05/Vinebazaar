package com.vinebazaar.daoImp;

import com.vinebazaar.dao.OrderItemDAO;
import com.vinebazaar.model.OrderItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDAOImp implements OrderItemDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/vinebazaar";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    private static final String INSERT_QUERY = "INSERT INTO order_items (order_id, product_id, quantity) VALUES (?, ?, ?)";
    private static final String SELECT_BY_ORDER_ID_QUERY = "SELECT * FROM order_items WHERE order_id = ?";

    public OrderItemDAOImp() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    @Override
    public boolean addOrderItem(OrderItem item) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_QUERY)) {
            stmt.setString(1, item.getOrderId());
            stmt.setInt(2, item.getProductId());
            stmt.setInt(3, item.getQuantity());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<OrderItem> getItemsByOrderId(String orderId) {
        List<OrderItem> items = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_ORDER_ID_QUERY)) {
            stmt.setString(1, orderId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                OrderItem item = new OrderItem(
                        rs.getInt("id"),
                        rs.getString("order_id"),
                        rs.getInt("product_id"),
                        rs.getInt("quantity")
                );
                items.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }
}