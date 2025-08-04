package com.vinebazaar.servlet;

import com.vinebazaar.dao.OrderDAO;
import com.vinebazaar.daoImp.OrderDAOImp;
import com.vinebazaar.model.Cart;
import com.vinebazaar.model.CartItem;
import com.vinebazaar.model.Order;
import com.vinebazaar.model.User;
import com.vinebazaar.util.IDGenerator;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private OrderDAO orderDAO;

    @Override
    public void init() throws ServletException {
        orderDAO = new OrderDAOImp();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(true);

        // Redirect to login if user not logged in
        if (session.getAttribute("user") == null) {
            session.setAttribute("redirectAfterLogin", "PlaceOrderServlet");
            response.sendRedirect("login.jsp");
            return;
        }

        // Redirect to cart if no cart is present
        if (session.getAttribute("cart") == null) {
            response.sendRedirect("cart.jsp");
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");
        User user = (User) session.getAttribute("user");

        if (cart.getItems().isEmpty()) {
            response.sendRedirect("cart.jsp");
            return;
        }

        String address = request.getParameter("address");
        if (address == null || address.trim().isEmpty()) {
            request.setAttribute("error", "Delivery address is required.");
            request.getRequestDispatcher("checkout.jsp").forward(request, response);
            return;
        }

        // Calculate total
        double total = 0;
        for (CartItem item : cart.getItems().values()) {
            total += item.getPrice() * item.getQuantity();
        }

        // Generate custom order ID using utility
        String orderId = IDGenerator.generateOrderID();

        // Create order object
        Order order = new Order();
        order.setId(orderId); // Set generated ID
        order.setUserId(user.getId());
        order.setTotalPrice(total);
        order.setStatus("Placed");
        order.setAddress(address);
        order.setOrderTime(new Timestamp(System.currentTimeMillis()));

        // Place the order using DAO
        boolean success = orderDAO.placeOrder(orderId, order, cart.getItems());

        if (success) {
            session.setAttribute("lastOrder", order);
            session.removeAttribute("cart");
            response.sendRedirect("orderconfirmation.jsp");
        } else {
            request.setAttribute("error", "Failed to place the order.");
            request.getRequestDispatcher("checkout.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("checkout.jsp");
    }
}
