package com.vinebazaar.servlet.admin;

import com.vinebazaar.dao.OrderDAO;
import com.vinebazaar.daoImp.OrderDAOImp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/updateOrderStatus")
public class UpdateOrderStatusServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private OrderDAO orderDAO = new OrderDAOImp();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String orderId = request.getParameter("orderId");
        String newStatus = request.getParameter("status");

        orderDAO.updateOrderStatus(orderId, newStatus);

        response.sendRedirect("orders"); // back to admin order list
    }
}
