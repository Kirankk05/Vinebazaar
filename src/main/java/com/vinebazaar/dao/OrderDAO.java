package com.vinebazaar.dao;

import java.util.List;
import java.util.Map;

import com.vinebazaar.model.CartItem;
import com.vinebazaar.model.Order;

public interface OrderDAO {
    
	boolean placeOrder(String orderId, Order order, Map<Integer, CartItem> cartItems);


    List<Order> getOrdersByUser(int userId);

    List<Order> getAllOrders();

    boolean updateOrderStatus(String orderId, String status);

    Order getOrderById(String orderId);

    boolean deleteOrder(int orderId);

    List<Order> getOrdersByAddress(String addressKeyword);

    List<Order> getNewPlacedOrders();

    List<String> getDistinctVillages();

    List<Order> getPlacedOrdersByAdminId(int adminId);

    
    List<Order> getNewPlacedOrdersByVillage(String village);
}
