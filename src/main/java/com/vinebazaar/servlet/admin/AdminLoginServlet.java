package com.vinebazaar.servlet.admin;

import com.vinebazaar.model.Admin;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/admin_login")
public class AdminLoginServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final String URL = "jdbc:mysql://localhost:3306/vinebazaar";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASS)) {

                String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, username);
                    stmt.setString(2, password);

                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        Admin admin = new Admin();
                        admin.setId(rs.getInt("id"));
                        admin.setUsername(rs.getString("username"));
                        admin.setVillage(rs.getString("village"));

                        HttpSession session = request.getSession();
                        session.setAttribute("admin", admin); // ✅ Store admin in session

                        response.sendRedirect("admin/orders"); // ✅ Go to servlet, not JSP
                    } else {
                        request.setAttribute("error", "Invalid admin credentials.");
                        request.getRequestDispatcher("admin_login.jsp").forward(request, response);
                    }
                }
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
