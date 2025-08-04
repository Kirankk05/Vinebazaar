<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="javax.servlet.http.Cookie" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login - VineBazaar</title>
    <link rel="stylesheet" href="css/vinebazaar.css">
    <link rel="stylesheet" href="css/auth.css">
    <link rel="icon" href="images/VineBazaar logo.png">
</head>
<body>

<header>
    <div class="logo">🍇 VineBazaar</div>
    <nav>
        <ul>
            <li><a href="home.jsp">Home</a></li>
            <li><a href="login.jsp">User Login</a></li>
        </ul>
    </nav>
</header>

<div class="auth-container">
    <h2>Admin Login</h2>

    <form action="admin_login" method="post">
        <label for="username">Username</label>
        <input type="text" name="username" id="username" required
               value="<%= request.getAttribute("savedAdminUsername") != null ? request.getAttribute("savedAdminUsername") : "" %>">

        <label for="password">Password</label>
        <input type="password" name="password" id="password" required>

        <input type="submit" value="Login">

        <p style="color: red;">
            <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
        </p>
    </form>
</div>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
</footer>

</body>
</html>
