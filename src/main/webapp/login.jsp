<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="javax.servlet.http.Cookie" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - VineBazaar</title>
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
            <li><a href="signup.jsp">Sign Up</a></li>
        </ul>
    </nav>
</header>

<div class="auth-container">
    <h2>Login to Your Account</h2>

    <form action="login" method="post">
    <label for="phone">Phone Number</label>
    <input type="text" id="phone" name="phone" required 
           value="<%= (request.getAttribute("savedPhone") != null) ? request.getAttribute("savedPhone") : "" %>">

    <label for="password">Password</label>
    <input type="password" id="password" name="password" required
           value="<%= (request.getAttribute("savedPassword") != null) ? request.getAttribute("savedPassword") : "" %>">

    <input type="submit" value="Login">
</form>


    <div class="signup-link">
        Don't have an account? <a href="signup.jsp">Sign Up</a>
    </div>
</div>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
</footer>

</body>
</html>
