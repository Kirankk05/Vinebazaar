<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vinebazaar.model.Order" %>
<%@ page import="com.vinebazaar.model.OrderItem" %>
<%@ page import="com.vinebazaar.dao.OrderItemDAO" %>
<%@ page import="com.vinebazaar.daoImp.OrderItemDAOImp" %>

<%
    List<Order> newOrders = (List<Order>) request.getAttribute("newOrders");
    String searchResult = (String) request.getAttribute("searchResult");
    OrderItemDAO orderItemDAO = new OrderItemDAOImp();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Warehouse Orders</title>
     <link rel="icon" href="images/VineBazaar logo.png">
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
        }
        h2 {
            text-align: center;
            margin-top: 20px;
        }
        form {
            text-align: center;
            margin-bottom: 20px;
        }
        input[type="number"] {
            padding: 8px;
            width: 200px;
            margin-right: 8px;
        }
        label {
            margin-right: 10px;
            font-size: 14px;
        }
        button, input[type="submit"] {
            padding: 8px 16px;
            background-color: #4B1248;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        button:hover, input[type="submit"]:hover {
            background-color: #631a5f;
        }
        table {
            width: 90%;
            margin: 0 auto 30px auto;
            border-collapse: collapse;
            background-color: #fff;
        }
        th, td {
            border: 1px solid #ccc;
            padding: 12px;
            text-align: center;
        }
        th {
            background-color: #4B1248;
            color: white;
        }
        .no-orders {
            text-align: center;
            margin-top: 40px;
            font-size: 18px;
            color: #777;
        }
        ul {
            list-style-type: none;
            padding-left: 0;
        }
        .message {
            text-align: center;
            font-weight: bold;
            color: green;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>

<h2>All Newly Placed Orders</h2>

<form method="get" action="orders">
    <input type="number" name="adminId" placeholder="Enter Admin ID to filter by village" />
    <label>
        <input type="checkbox" name="viewAll" value="true" />
        View All Orders
    </label>
    <input type="submit" value="Filter" />
</form>

<% if ("dispatched".equals(request.getParameter("msg"))) { %>
    <div class="message">✅ Order successfully marked as dispatched!</div>
<% } %>

<% if (searchResult != null) { %>
    <p style="text-align:center; font-weight: bold; color: #4B1248;"><%= searchResult %></p>
<% } %>

<% if (newOrders == null || newOrders.isEmpty()) { %>
    <div class="no-orders">No placed orders found.</div>
<% } else { %>
    <table>
        <tr>
            <th>Order ID</th>
            <th>User ID</th>
            <th>Address</th>
            <th>Total Price</th>
            <th>Order Time</th>
            <th>Status</th>
            <th>Items</th>
            <th>Action</th>
        </tr>
        <% for (Order order : newOrders) { %>
        <tr>
            <td><%= order.getId() %></td>
            <td><%= order.getUserId() %></td>
            <td><%= order.getAddress() %></td>
            <td>₹<%= order.getTotalPrice() %></td>
            <td><%= order.getOrderTime() %></td>
            <td><%= order.getStatus() %></td>
            <td>
                <ul>
                <%
                    List<OrderItem> items = orderItemDAO.getItemsByOrderId(order.getId());
                    for (OrderItem item : items) {
                %>
                    <li>Product ID: <%= item.getProductId() %>, Qty: <%= item.getQuantity() %></li>
                <% } %>
                </ul>
            </td>
            <td>
               <form method="post" action="<%= request.getContextPath() %>/dispatch">
                    <input type="hidden" name="orderId" value="<%= order.getId() %>">
                    <button type="submit">Mark as Dispatched</button>
                </form>
            </td>
        </tr>
        <% } %>
    </table>
<% } %>

</body>
</html>
