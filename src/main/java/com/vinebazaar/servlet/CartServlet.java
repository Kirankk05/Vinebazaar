package com.vinebazaar.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.vinebazaar.dao.ProductDAO;
import com.vinebazaar.daoImp.ProductDAOImp;
import com.vinebazaar.model.Cart;
import com.vinebazaar.model.CartItem;
import com.vinebazaar.model.Product;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ProductDAO productDAO;

    @Override
    public void init() {
        productDAO = new ProductDAOImp(); // Replace with your actual implementation
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String productIdStr = request.getParameter("productId");

        if (action == null || productIdStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing required parameters.");
            return;
        }

        int productId = Integer.parseInt(productIdStr);

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        switch (action) {
            case "add":
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                Product product = productDAO.getProductById(productId);
                if (product != null) {
                    CartItem item = new CartItem(
                            product.getId(),
                            product.getName(),
                            product.getBrand(),
                            product.getCategory(),
                            quantity,
                            product.getPrice()
                    );
                    cart.addItem(item);
                }
                break;

            case "update":
                int updatedQty = Integer.parseInt(request.getParameter("quantity"));
                cart.updateItem(productId, updatedQty);
                break;

            case "remove":
                cart.removeItem(productId);
                break;

            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action.");
                return;
        }

        response.sendRedirect("cart.jsp");
    }

}
