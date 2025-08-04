<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.vinebazaar.model.User" %>
<%@ page import="java.util.*, com.vinebazaar.model.Product" %>

<%
    User loggedInUser = (User) session.getAttribute("user");
    List<Product> productList = (List<Product>) request.getAttribute("products");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Products - VineBazaar</title>
    <link rel="stylesheet" href="css/vinebazaar.css">
    <link rel="icon" href="images/VineBazaar logo.png">
    <style>
          .quantity-input {
              width: 50px; 
              padding: 4px;
              text-align: center;
           }
    </style>
</head>
<body>

<header>
    <div class="logo">🍇 VineBazaar</div>
    <nav>
        <ul>
            <li><a href="home.jsp">Home</a></li>
            <% if (loggedInUser != null) { %>
                <li><a href="products">Catalog</a></li>
                <li><a href="cart.jsp">Cart</a></li>
                <li><a href="orderhistory.jsp">Orders</a></li>
                <li><span class="welcome-msg">Welcome, <b><%= loggedInUser.getName() %></b></span></li>
                <li><a href="logout.jsp">Logout</a></li>
            <% } else { %>
                <li><a href="login.jsp">Login</a></li>
                <li><a href="register.jsp">Sign Up</a></li>
            <% } %>
        </ul>
    </nav>
</header>

<section class="products">
    <h2>Products</h2>
    <div class="product-grid">
        <%
            if (productList != null && !productList.isEmpty()) {
                for (Product p : productList) {
        %>
        <div class="product-card">
            <img src="<%= p.getImageUrl() %>" alt="<%= p.getName() %>">
            <h3><%= p.getName() %></h3>
            <p>Brand: <%= p.getBrand() %></p>
            <p>Price: ₹<%= p.getPrice() %></p>

            <p class="availability <%= p.isAvailable() ? "available" : "unavailable" %>">
                <%= p.isAvailable() ? "Available" : "Not Available" %>
            </p>

            <form action="cart" method="post">
    <label for="qty-<%= p.getId() %>">Qty:</label>
    <input
        type="number"
        id="qty-<%= p.getId() %>"
        name="quantity"
        value="1"
        min="1"
        class="quantity-input"
        <%= p.isAvailable() ? "" : "disabled" %> />

    <input type="hidden" name="productId" value="<%= p.getId() %>">
    <input type="hidden" name="action" value="add"> <!-- ✅ Required for CartServlet -->

    <button type="submit" class="add-btn" <%= p.isAvailable() ? "" : "disabled" %>>
        Add to Cart
    </button>
</form>

        </div>
        <%
                }
            } else {
        %>
        <p class="no-products">No products found in this category.</p>
        <%
            }
        %>
    </div>
</section>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
</footer>

</body>
</html>
