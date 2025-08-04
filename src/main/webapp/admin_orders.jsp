<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.vinebazaar.model.Order" %>
<%@ page import="com.vinebazaar.model.OrderItem" %>
<%@ page import="com.vinebazaar.dao.OrderItemDAO" %>
<%@ page import="com.vinebazaar.daoImp.OrderItemDAOImp" %>

<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    OrderItemDAO orderItemDAO = new OrderItemDAOImp();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Orders</title>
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
        .search-box {
            text-align: center;
            margin: 20px;
        }
        .search-box input[type="text"] {
            padding: 8px;
            width: 250px;
            font-size: 14px;
        }
        .search-box input[type="submit"] {
            padding: 8px 12px;
            font-size: 14px;
            background-color: #4B1248;
            color: white;
            border: none;
            cursor: pointer;
        }
        table {
            width: 90%;
            margin: 20px auto;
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
        form {
            margin: 0;
        }
        select, button {
            padding: 6px 10px;
        }
        .no-orders {
            text-align: center;
            margin-top: 50px;
            font-size: 18px;
            color: #777;
        }
    </style>
</head>
<body>
    <h2>Orders in Your Village</h2>

    <div class="search-box">
        <form action="orders" method="get">
            <input type="text" name="orderId" placeholder="Search by Order ID">
            <input type="submit" value="Search">
        </form>
        <%
            if (request.getParameter("orderId") != null) {
        %>
        <form action="orders" method="get" style="display:inline-block; margin-left: 10px;">
            <input type="submit" value="Show All Orders">
        </form>
        <%
            }
        %>
    </div>

    <%
        if (orders == null || orders.isEmpty()) {
    %>
        <div class="no-orders">No orders found.</div>
    <%
        } else {
    %>
        <table>
            <tr>
                <th>Order ID</th>
                <th>User ID</th>
                <th>Address</th>
                <th>Total Price</th>
                <th>Order Time</th>
                <th>Status</th>
                <th>Update Status</th>
                <th>Items</th>
            </tr>

            <%
                for (Order order : orders) {
            %>
                <tr>
                    <td><%= order.getId() %></td>
                    <td><%= order.getUserId() %></td>
                    <td><%= order.getAddress() %></td>
                    <td><%= order.getTotalPrice() %></td>
                    <td><%= order.getOrderTime() %></td>
                    <td><%= order.getStatus() %></td>
                    <td>
                        <form action="updateOrderStatus" method="post">
                            <input type="hidden" name="orderId" value="<%= order.getId() %>"/>
                            <select name="status">
                                <option value="Shipped" <%= "Shipped".equals(order.getStatus()) ? "selected" : "" %>>Shipped</option>
                                <option value="Delivered" <%= "Delivered".equals(order.getStatus()) ? "selected" : "" %>>Delivered</option>
                            </select>
                            <button type="submit">Update</button>
                        </form>
                    </td>
                    <td>
                        <ul>
                        <%
                            List<OrderItem> items = orderItemDAO.getItemsByOrderId(order.getId());
                            for (OrderItem item : items) {
                        %>
                            <li>Product ID: <%= item.getProductId() %>, Qty: <%= item.getQuantity() %></li>
                        <%
                            }
                        %>
                        </ul>
                    </td>
                </tr>
            <%
                }
            %>
        </table>
    <%
        }
    %>
</body>
</html>
