<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.vinebazaar.model.User" %>
<%
    User loggedInUser = (User) session.getAttribute("user");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Home - VineBazaar</title>
    <link rel="stylesheet" href="css/vinebazaar.css">
    <link rel="icon" href="images/VineBazaar logo.png">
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
                <li class="welcome-msg">Welcome, <b><%= loggedInUser.getName() %></b></li>
                <li><a href="logout.jsp">Logout</a></li>
            <% } else { %>
                <li><a href="login.jsp">Login</a></li>
                <li><a href="signup.jsp">Sign Up</a></li>
            <% } %>
        </ul>
    </nav>
</header>

<main>
    <div class="hero">
        <h1>Welcome to VineBazaar</h1>
        <p>Everything your grape farm needs – just a shop away.</p>
    </div>

    <section id="products" class="products">
        <h2>Our Categories</h2>
        <div class="product-grid">
            <div class="product-card">
                <img src="images/fertilizers.jpeg" alt="Fertilizers">
                <h3>Fertilizers</h3>
                <p>High-quality nutrients for your crops</p>
                <form action="products" method="get">
                    <input type="hidden" name="category" value="fertilizer">
                    <button type="submit">Explore</button>
                </form>
            </div>

            <div class="product-card">
                <img src="images/pesticide.jpeg" alt="Pesticides">
                <h3>Pesticides</h3>
                <p>Protect your plants from harmful pests</p>
                <form action="products" method="get">
                    <input type="hidden" name="category" value="pesticide">
                    <button type="submit">Explore</button>
                </form>
            </div>

            <div class="product-card">
                <img src="images/seeds.jpg" alt="Seeds">
                <h3>Seeds</h3>
                <p>Top-quality seeds for higher yield</p>
                <form action="products" method="get">
                    <input type="hidden" name="category" value="Seeds">
                    <button type="submit">Explore</button>
                </form>
            </div>
        </div>
    </section>
</main>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
    <br>
    <a href="admin_login.jsp" style="font-size: 0.9em; color: #ccc; margin-right: 15px;">Admin Login</a>
    <a href="warehouse_login.jsp" style="font-size: 0.9em; color: #ccc;">Warehouse Login</a>
</footer>



</body>
</html>
