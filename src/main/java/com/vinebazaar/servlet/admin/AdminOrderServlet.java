package com.vinebazaar.servlet.admin;

import com.vinebazaar.dao.OrderDAO;
import com.vinebazaar.daoImp.OrderDAOImp;
import com.vinebazaar.model.Admin;
import com.vinebazaar.model.Order;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/admin/orders")
public class AdminOrderServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private OrderDAO orderDAO = new OrderDAOImp();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect("admin_login.jsp");
            return;
        }

        Admin admin = (Admin) session.getAttribute("admin");
        String village = admin.getVillage();

        String orderIdParam = request.getParameter("orderId");
        List<Order> orders;
        String searchResult;

        if (orderIdParam != null && !orderIdParam.trim().isEmpty()) {
            try {
                String orderId = orderIdParam.trim();
                Order order = orderDAO.getOrderById(orderId);

                if (order != null && order.getAddress().toLowerCase().contains(village.toLowerCase())) {
                    orders = new ArrayList<>();
                    orders.add(order);
                    searchResult = "Showing result for Order ID: " + orderId;
                } else {
                    orders = new ArrayList<>();
                    searchResult = "No order found with ID " + orderId + " in your village.";
                }
            } catch (NumberFormatException e) {
                orders = new ArrayList<>();
                searchResult = "Invalid Order ID format.";
            }
        } else {
            orders = orderDAO.getOrdersByAddress(village);
            searchResult = "Showing all orders for your village.";
        }

        request.setAttribute("orders", orders);
        request.setAttribute("searchResult", searchResult);
        request.getRequestDispatcher("/admin_orders.jsp").forward(request, response);
    }
}
