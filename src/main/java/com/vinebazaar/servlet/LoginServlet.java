package com.vinebazaar.servlet;

import com.vinebazaar.dao.UserDAO;
import com.vinebazaar.daoImp.UserDAOImp;
import com.vinebazaar.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAOImp();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String phone = request.getParameter("phone");
        String password = request.getParameter("password");

        User user = userDAO.loginUser(phone, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            // Redirect to destination after login
            String redirectPage = (String) session.getAttribute("redirectAfterLogin");
            if (redirectPage != null) {
                session.removeAttribute("redirectAfterLogin");
                response.sendRedirect(redirectPage);
            } else {
                response.sendRedirect("home.jsp");
            }

        } else {
            request.setAttribute("error", "Invalid phone or password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    // Handle GET so it doesn't show 405
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.jsp");
    }
}
