<%@ page contentType="text/html;charset=UTF-8" language="java" session="true" %>
<%@ page import="java.util.Map" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vinebazaar.model.Cart" %>
<%@ page import="com.vinebazaar.model.CartItem" %>
<%@ page import="com.vinebazaar.model.User" %>
<%@ page import="com.vinebazaar.dao.VillageDAO" %>
<%@ page import="com.vinebazaar.daoImp.VillageDAOImp" %>
<%@ page import="java.sql.*" %>
<%@ page import="java.sql.DriverManager" %>
<%@ page import="java.util.ArrayList" %>


<%
    Cart cart = (Cart) session.getAttribute("cart");
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    if (cart == null || cart.getItems().isEmpty()) {
        response.sendRedirect("cart.jsp");
        return;
    }

    
Connection conn = null;
List<String> villageList = new ArrayList<>();
try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/vinebazaar", "root", "root"); // replace your_password

    VillageDAO villageDAO = new VillageDAOImp(conn);
    villageList = villageDAO.getAllDeliveryVillages();
} catch (Exception e) {
    e.printStackTrace();
} finally {
    if (conn != null) {
        try {
            conn.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

%>

<!DOCTYPE html>
<html>
<head>
    <title>Checkout - VineBazaar</title>
    <link rel="icon" href="images/VineBazaar logo.png">
    <link rel="stylesheet" href="css/vinebazaar.css">
    <style>
        html, body {
            height: 100%;
            margin: 0;
            display: flex;
            flex-direction: column;
            font-family: 'Segoe UI', sans-serif;
        }

        .checkout-container {
            width: 90%;
            max-width: 1000px;
            margin: 60px auto;
            background: rgba(255, 255, 255, 0.1);
            padding: 2rem;
            border-radius: 12px;
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
        }

        h2 {
            text-align: center;
            color: #4B1248;
            margin-bottom: 1.5rem;
        }

        form {
            display: flex;
            flex-direction: column;
            gap: 1rem;
        }

        input, textarea, select {
            padding: 10px;
            border-radius: 6px;
            border: 1px solid #999;
            background-color: rgba(255, 255, 255, 0.5);
            font-size: 16px;
        }

        input[readonly], select:disabled {
            background-color: rgba(255, 255, 255, 0.3);
            cursor: not-allowed;
        }

        .edit-btn {
            background-color: transparent;
            border: 1px solid #4B1248;
            color: #4B1248;
            padding: 6px 12px;
            border-radius: 6px;
            cursor: pointer;
            align-self: flex-end;
        }

        .place-order-btn {
            background-color: #4B1248;
            color: white;
            border: none;
            padding: 12px;
            border-radius: 6px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        .place-order-btn:hover {
            background-color: #6a1b9a;
        }

        .cart-summary {
            margin-top: 2rem;
            background-color: rgba(255, 255, 255, 0.3);
            padding: 1rem;
            border-radius: 8px;
        }

        .cart-summary h3 {
            color: #4B1248;
        }

        footer {
            margin-top: auto;
            text-align: center;
            padding: 1rem;
            font-size: 14px;
            color: #333;
            background-color: rgba(255, 255, 255, 0.3);
        }
    </style>

    <script>
        function enableEdit() {
            document.getElementById('name').removeAttribute('readonly');
            document.getElementById('phone').removeAttribute('readonly');
            document.getElementById('address').removeAttribute('disabled'); // Enable village select
        }
    </script>
</head>
<body>

<div class="checkout-container">
    <h2>Checkout</h2>

    <form action="PlaceOrderServlet" method="post">
        <input type="text" id="name" name="name" value="<%= user.getName() %>" readonly required>

        <!-- Village dropdown -->
        <select id="address" name="address" disabled required>
            <option value="">-- Select Delivery Village --</option>
            <% for (String village : villageList) { %>
                <option value="<%= village %>" <%= village.equals(user.getVillage()) ? "selected" : "" %>><%= village %></option>
            <% } %>
        </select>

        <input type="tel" id="phone" name="phone" value="<%= user.getPhone() %>" readonly required>
        <textarea name="notes" placeholder="Order Notes (Optional)" rows="3"></textarea>

        <button type="button" class="edit-btn" onclick="enableEdit()">Edit Delivery Details</button>

        <div class="cart-summary">
            <h3>Order Summary</h3>
            <ul>
                <%
                    double total = 0;
                    for (Map.Entry<Integer, CartItem> entry : cart.getItems().entrySet()) {
                        CartItem item = entry.getValue();
                        double subtotal = item.getPrice() * item.getQuantity();
                        total += subtotal;
                %>
                <li><%= item.getName() %> (x<%= item.getQuantity() %>) - ₹<%= String.format("%.2f", subtotal) %></li>
                <%
                    }
                %>
            </ul>
            <p><strong>Total: ₹<%= String.format("%.2f", total) %></strong></p>
        </div>

        <button type="submit" class="place-order-btn">Place Order</button>
    </form>
</div>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
</footer>

</body>
</html>
