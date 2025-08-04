package com.vinebazaar.dao;

import java.util.List;

import com.vinebazaar.model.OrderItem;

public interface OrderItemDAO {

	 boolean addOrderItem(OrderItem item);
	 List<OrderItem> getItemsByOrderId(String orderId);
}
