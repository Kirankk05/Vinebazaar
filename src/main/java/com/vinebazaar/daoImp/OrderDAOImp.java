package com.vinebazaar.daoImp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.vinebazaar.dao.OrderDAO;
import com.vinebazaar.dao.OrderItemDAO;
import com.vinebazaar.model.CartItem;
import com.vinebazaar.model.Order;
import com.vinebazaar.model.OrderItem;

public class OrderDAOImp implements OrderDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/vinebazaar";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    private OrderItemDAO orderItemDAO = new OrderItemDAOImp();

    public OrderDAOImp() {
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
    public boolean placeOrder(String orderId, Order order, Map<Integer, CartItem> cartItems) {
        String insertOrderSQL = "INSERT INTO orders (id, user_id, total_price, address, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertOrderSQL)) {

            stmt.setString(1, orderId);  // ID is passed from servlet
            stmt.setInt(2, order.getUserId());
            stmt.setDouble(3, order.getTotalPrice());
            stmt.setString(4, order.getAddress());
            stmt.setString(5, order.getStatus() != null ? order.getStatus() : "Pending");

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                for (CartItem cartItem : cartItems.values()) {
                    OrderItem item = new OrderItem(0, orderId, cartItem.getProductId(), cartItem.getQuantity());
                    orderItemDAO.addOrderItem(item);
                }
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public List<Order> getOrdersByUser(int userId) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE user_id = ? ORDER BY order_time DESC";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                orders.add(extractOrder(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY order_time DESC";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                orders.add(extractOrder(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    @Override
    public boolean updateOrderStatus(String orderId, String status) {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setString(2, orderId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public Order getOrderById(String orderId) {
        String sql = "SELECT * FROM orders WHERE id = ?";
        Order order = null;

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, orderId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                order = extractOrder(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return order;
    }

    @Override
    public boolean deleteOrder(int orderId) {
        String sql = "DELETE FROM orders WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, orderId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<Order> getOrdersByAddress(String addressKeyword) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE address LIKE ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + addressKeyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                orders.add(extractOrder(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    @Override
    public List<Order> getNewPlacedOrders() {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE status = 'Placed'";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                orders.add(extractOrder(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }

    @Override
    public List<String> getDistinctVillages() {
        List<String> villages = new ArrayList<>();
        String sql = "SELECT DISTINCT village FROM admins WHERE village IS NOT NULL AND village != '' ORDER BY village";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                villages.add(rs.getString("village"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return villages;
    }

    @Override
    public List<Order> getPlacedOrdersByAdminId(int adminId) {
        List<Order> orders = new ArrayList<>();

        try (Connection conn = getConnection()) {
            String sql = "SELECT o.* FROM orders o " +
                         "JOIN admins a ON o.address LIKE CONCAT('%', a.village, '%') " +
                         "WHERE o.status = 'Placed' AND a.id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, adminId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setId(rs.getString("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalPrice(rs.getDouble("total_price"));
                order.setStatus(rs.getString("status"));
                order.setAddress(rs.getString("address"));
                order.setOrderTime(rs.getTimestamp("order_time"));
                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }


    private Order extractOrder(ResultSet rs) throws SQLException {
        return new Order(
                rs.getString("id"),
                rs.getInt("user_id"),
                rs.getDouble("total_price"),
                rs.getString("status"),
                rs.getString("address"),
                rs.getTimestamp("order_time")
        );
    }
    @Override
    public List<Order> getNewPlacedOrdersByVillage(String village) {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE status = 'Placed' AND address LIKE ? ORDER BY order_time DESC";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + village + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Order order = new Order();
                order.setId(rs.getString("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalPrice(rs.getDouble("total_price"));
                order.setStatus(rs.getString("status"));
                order.setAddress(rs.getString("address"));
                order.setOrderTime(rs.getTimestamp("order_time"));

                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }


}
