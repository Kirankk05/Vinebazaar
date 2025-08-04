package com.vinebazaar.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.vinebazaar.dao.UserDAO;
import com.vinebazaar.daoImp.UserDAOImp;
import com.vinebazaar.model.User;

@WebServlet("/register")
public class SignupServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAOImp(); // Use your implementation class
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String village = request.getParameter("village");

        User user = new User();
        user.setName(name);
        user.setPhone(phone);
        user.setPassword(password);
        user.setVillage(village);

        boolean success = userDAO.registerUser(user);

        if (success) {
            response.sendRedirect("login.jsp");
        } else {
            request.setAttribute("error", "Registration failed. Phone may already exist.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
