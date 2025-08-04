package com.vinebazaar.servlet.warehouse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.vinebazaar.model.WarehouseUser;

@WebServlet("/warehouseLogin")
public class WarehouseLoginServlet extends HttpServlet {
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

                String sql = "SELECT * FROM warehouse_users WHERE username = ? AND password = ?";
                try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                    stmt.setString(1, username);
                    stmt.setString(2, password);

                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        WarehouseUser user = new WarehouseUser();
                        user.setId(rs.getInt("id"));
                        user.setUsername(rs.getString("username"));

                        // ✅ Optional: store village if your table has it
                        try {
                            user.setVillage(rs.getString("village"));
                        } catch (SQLException ignored) {
                            // Skip if 'village' column not present
                        }

                        HttpSession session = request.getSession();
                        session.setAttribute("warehouseUser", user);

                        // ✅ Correct redirect to servlet mapped at /warehouse/orders
                        response.sendRedirect("warehouse/orders");
                    } else {
                        request.setAttribute("error", "Invalid warehouse login.");
                        request.getRequestDispatcher("/warehouse_login.jsp").forward(request, response);
                    }
                }
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
