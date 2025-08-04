package com.vinebazaar.servlet.warehouse;

import com.vinebazaar.dao.OrderDAO;
import com.vinebazaar.daoImp.OrderDAOImp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/dispatch")
public class DispatchOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final OrderDAO orderDAO = new OrderDAOImp();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String orderId = request.getParameter("orderId");
            orderDAO.updateOrderStatus(orderId, "Dispatched");

            // ✅ Corrected redirect path
            response.sendRedirect(request.getContextPath() + "/warehouse/orders?msg=dispatched");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/warehouse/orders?msg=error");
        }
    }
}

