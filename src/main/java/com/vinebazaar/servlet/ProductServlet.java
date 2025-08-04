package com.vinebazaar.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.vinebazaar.dao.ProductDAO;
import com.vinebazaar.daoImp.ProductDAOImp;
import com.vinebazaar.model.Product;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ProductDAO productDAO;

    @Override
    public void init() {
        productDAO = new ProductDAOImp(); 
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String category = request.getParameter("category");
        List<Product> products;

        if (category != null && !category.isEmpty()) {
            products = productDAO.getProductsByCategory(category);
        } else {
            products = productDAO.getAllProducts();
        }
  
        request.setAttribute("products", products);
        request.setAttribute("selectedCategory", category);
        request.getRequestDispatcher("product.jsp").forward(request, response);
    }
}
