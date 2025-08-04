<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="com.vinebazaar.model.Order" %>
<%@ page import="java.text.SimpleDateFormat" %>

<%
    Order lastOrder = (Order) session.getAttribute("lastOrder");
    if (lastOrder == null) {
        response.sendRedirect("home.jsp");
        return;
    }

    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Confirmation - VineBazaar</title>
    <link rel="stylesheet" href="css/card-style.css">
    <style>
        .confirmation-container {
            max-width: 600px;
            margin: 40px auto;
            padding: 25px;
            background-color: #f3f3f3;
            border-radius: 12px;
            text-align: center;
            box-shadow: 0 0 12px rgba(0, 0, 0, 0.1);
        }
        h1 {
            color: #4CAF50;
        }
        .info {
            margin: 15px 0;
            font-size: 16px;
        }
        .back-btn {
            padding: 10px 18px;
            background-color: #4CAF50;
            border: none;
            color: white;
            border-radius: 6px;
            font-size: 15px;
            cursor: pointer;
            margin-top: 20px;
            text-decoration: none;
        }
        .back-btn:hover {
            background-color: #3e8e41;
        }
    </style>
</head>
<body>

<div class="confirmation-container">
    <h1>🎉 Order Placed Successfully!</h1>
    <div class="info"><strong>Order ID:</strong> #<%= lastOrder.getId() %></div>
    <div class="info"><strong>Order Date:</strong> <%= sdf.format(lastOrder.getOrderTime()) %></div>
    <div class="info"><strong>Delivery Address:</strong> <%= lastOrder.getAddress() %></div>
    <div class="info"><strong>Total Amount:</strong> ₹<%= String.format("%.2f", lastOrder.getTotalPrice()) %></div>
    <div class="info"><strong>Status:</strong> <%= lastOrder.getStatus() %></div>

    <a href="home.jsp" class="back-btn">Continue Shopping</a>
</div>

</body>
</html>
