<%@ page contentType="text/html;charset=UTF-8" language="java" session="true" %>
<%@ page import="java.util.Map" %>
<%@ page import="com.vinebazaar.model.Cart" %>
<%@ page import="com.vinebazaar.model.CartItem" %>

<%
    Cart cart = (Cart) session.getAttribute("cart");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Your Cart - VineBazaar</title>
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

        body {
            flex: 1;
        }

        .cart-container {
            width: 95%;
            max-width: 1100px; /* widened */
            margin: 60px auto;
            background: rgba(255, 255, 255, 0.1);
            padding: 2rem;
            border-radius: 12px;
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
        }

        .cart-container h2 {
            text-align: center;
            color: #4B1248;
            margin-bottom: 1.5rem;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 1.5rem;
        }

        th, td {
            padding: 12px;
            text-align: center;
            border-bottom: 1px solid #ccc;
        }

        th {
            background-color: #4B1248;
            color: white;
        }

        td {
            background-color: rgba(255, 255, 255, 0.3);
            color: #333;
        }

        .total-row {
            font-weight: bold;
            background-color: rgba(75, 18, 72, 0.2);
        }

        .cart-buttons {
            display: flex;
            justify-content: space-between;
            gap: 10px;
        }

        .cart-buttons a {
            padding: 10px 20px;
            border: none;
            border-radius: 6px;
            background-color: #4B1248;
            color: white;
            font-weight: bold;
            text-decoration: none;
            transition: background-color 0.3s;
        }

        .cart-buttons a:hover {
            background-color: #6a1b9a;
        }

        .update-form {
            display: flex;
            align-items: center;
            gap: 5px;
            justify-content: center;
        }

        .update-form input[type="number"] {
            width: 60px;
            padding: 5px;
            border-radius: 4px;
            border: 1px solid #999;
            background-color: transparent;
        }

        .update-form button {
            background-color: #4B1248;
            color: white;
            border: none;
            padding: 4px 10px;
            border-radius: 4px;
            cursor: pointer;
        }

        .update-form button:hover {
            background-color: #6a1b9a;
        }

        footer {
            margin-top: auto;
            text-align: center;
            padding: 1rem;
            font-size: 14px;
            color: black;
            background-color: #4B1248;
        }
    </style>
</head>
<body>

<div class="cart-container">
    <h2>Your Shopping Cart</h2>

    <%
        if (cart == null || cart.getItems().isEmpty()) {
    %>
        <p style="text-align:center;">Your cart is empty.</p>
    <%
        } else {
            double total = 0;
    %>
        <table>
            <tr>
                <th>Item</th>
                <th>Brand</th>
                <th>Category</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Subtotal</th>
            </tr>
            <%
                for (Map.Entry<Integer, CartItem> entry : cart.getItems().entrySet()) {
                    CartItem item = entry.getValue();
                    double subtotal = item.getPrice() * item.getQuantity();
                    total += subtotal;
            %>
            <tr>
                <td><%= item.getName() %></td>
                <td><%= item.getBrand() %></td>
                <td><%= item.getCategory() %></td>
                <td>₹<%= item.getPrice() %></td>
                <td>
                    <form method="post" action="cart" class="update-form">
                        <input type="hidden" name="productId" value="<%= item.getProductId() %>" />
                        <input type="hidden" name="action" value="update" />
                        <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1" />
                        <button type="submit">Update</button>
                    </form>
                </td>
                <td>₹<%= String.format("%.2f", subtotal) %></td>
            </tr>
            <% } %>
            <tr class="total-row">
                <td colspan="5">Total</td>
                <td>₹<%= String.format("%.2f", total) %></td>
            </tr>
        </table>

        <div class="cart-buttons">
            <a href="home.jsp#products">🛒 Continue Shopping</a>
            <%
                Object user = session.getAttribute("user");
                if (user != null) {
            %>
                <a href="checkout.jsp">✅ Proceed to Checkout</a>
            <%
                } else {
            %>
                <a href="login.jsp">🔒 Login to Checkout</a>
            <%
                }
            %>
        </div>
    <%
        }
    %>
</div>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
</footer>

</body>
</html>
