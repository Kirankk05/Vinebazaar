package com.vinebazaar.servlet.warehouse;

import com.vinebazaar.dao.AdminDAO;
import com.vinebazaar.dao.OrderDAO;
import com.vinebazaar.daoImp.AdminDAOImp;
import com.vinebazaar.daoImp.OrderDAOImp;
import com.vinebazaar.model.Order;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/warehouse/orders")
public class WarehouseOrderServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private OrderDAO orderDAO;
    private AdminDAO adminDAO;

    @Override
    public void init() throws ServletException {
        orderDAO = new OrderDAOImp();
        adminDAO = new AdminDAOImp();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String adminIdParam = request.getParameter("adminId");
        String viewAllParam = request.getParameter("viewAll");

        List<Order> newOrders = null;
        String searchResult;

        try {
            if (viewAllParam != null && viewAllParam.equals("true")) {
                newOrders = orderDAO.getNewPlacedOrders();
                searchResult = "Showing all newly placed orders.";
            } else if (adminIdParam != null && !adminIdParam.trim().isEmpty()) {
                int adminId = Integer.parseInt(adminIdParam.trim());
                String village = adminDAO.getVillageByAdminId(adminId);
                if (village != null) {
                    newOrders = orderDAO.getNewPlacedOrdersByVillage(village);
                    searchResult = "Showing new orders for admin in village: " + village;
                } else {
                    searchResult = "No village assigned to Admin ID: " + adminId;
                }
            } else {
                newOrders = orderDAO.getNewPlacedOrders();
                searchResult = "Showing all newly placed orders.";
            }
        } catch (Exception e) {
            e.printStackTrace();
            searchResult = "Error retrieving orders.";
        }

        request.setAttribute("newOrders", newOrders);
        request.setAttribute("searchResult", searchResult);
        request.getRequestDispatcher("/warehouse_orders.jsp").forward(request, response);
    }
}
