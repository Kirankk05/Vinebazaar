<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vinebazaar.model.Order" %>
<%@ page import="com.vinebazaar.dao.OrderDAO" %>
<%@ page import="com.vinebazaar.daoImp.OrderDAOImp" %>
<%@ page import="com.vinebazaar.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    OrderDAO orderDAO = new OrderDAOImp();
    List<Order> orders = orderDAO.getOrdersByUser(user.getId());
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Orders - VineBazaar</title>
    <link rel="icon" href="images/VineBazaar logo.png">
    <link rel="stylesheet" href="css/vinebazaar.css">
    <style>
        body {
            background: url('images/bg-vineyard.jpg') no-repeat center center/cover;
            margin: 0;
            font-family: 'Segoe UI', sans-serif;
        }

        .container {
            max-width: 900px;
            margin: 50px auto;
            padding: 20px;
        }

        h2 {
            text-align: center;
            color: #4B1248;
            margin-bottom: 30px;
        }

        .order-card {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 16px;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
            padding: 20px 30px;
            margin-bottom: 25px;
            border-left: 6px solid #6a1b9a;
        }

        .order-card h3 {
            margin-top: 0;
            color: #6a1b9a;
        }

        .order-info {
            margin: 10px 0;
            color: #444;
        }

        .no-orders {
            text-align: center;
            font-size: 1.2rem;
            color: #555;
            margin-top: 30px;
            background: rgba(255,255,255,0.8);
            padding: 20px;
            border-radius: 12px;
        }

        .back-btn {
            text-align: center;
            margin-top: 40px;
        }

        .back-btn a {
            text-decoration: none;
            background-color: #4B1248;
            color: white;
            padding: 10px 25px;
            border-radius: 8px;
            transition: background 0.3s;
        }

        .back-btn a:hover {
            background-color: #6a1b9a;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>My Order History</h2>

    <%
        if (orders != null && !orders.isEmpty()) {
            for (Order order : orders) {
    %>
        <div class="order-card">
            <h3>Order #<%= order.getId() %></h3>
            <div class="order-info"><strong>Total Price:</strong> ₹<%= String.format("%.2f", order.getTotalPrice()) %></div>
            <div class="order-info"><strong>Status:</strong> <%= order.getStatus() %></div>
            <div class="order-info"><strong>Address:</strong> <%= order.getAddress() %></div>
            <div class="order-info"><strong>Ordered At:</strong> <%= order.getOrderTime() %></div>
        </div>
    <%
            }
        } else {
    %>
        <div class="no-orders">You have not placed any orders yet.</div>
    <%
        }
    %>

    <div class="back-btn">
        <a href="home.jsp">🏡 Back to Home</a>
    </div>
</div>

</body>
</html>
