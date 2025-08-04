<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%
    if (session != null) {
        session.invalidate();
    }

    // Remove remember-me cookies if set
    javax.servlet.http.Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (javax.servlet.http.Cookie c : cookies) {
            if (c.getName().equals("phone") || c.getName().equals("password")) {
                c.setMaxAge(0);
                c.setPath("/");
                response.addCookie(c);
            }
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Logged Out - VineBazaar</title>
    <link rel="stylesheet" href="css/vinebazaar.css">
    <link rel="stylesheet" href="css/auth.css">
    <link rel="icon" href="images/VineBazaar logo.png">
    <style>
    .button-group {
        display: flex;
        justify-content: center;
        gap: 20px;
        margin-top: 25px;
        flex-wrap: wrap;
    }

    .button-group a {
        background: linear-gradient(135deg, #6a1b9a, #8e24aa);
        color: white;
        text-decoration: none;
        padding: 12px 24px;
        border-radius: 30px;
        font-weight: 600;
        font-size: 15px;
        box-shadow: 0 4px 10px rgba(106, 27, 154, 0.3);
        transition: 0.2s ease;
    }

    .button-group a:hover {
        background: linear-gradient(135deg, #8e24aa, #ab47bc);
        box-shadow: 0 6px 14px rgba(106, 27, 154, 0.5);
        transform: translateY(-2px);
    }
</style>
    
    
</head>
<body>

<header>
    <div class="logo">🍇 VineBazaar</div>
    <nav>
        <ul>
            <li><a href="home.jsp">Home</a></li>
            <li><a href="login.jsp">Login</a></li>
        </ul>
    </nav>
</header>

<div class="auth-container">
    <h2>You have been logged out successfully.</h2>
    <div class="button-group">
        <a href="login.jsp">🔐 Login Again</a>
        <a href="home.jsp">🏠 Go to Home</a>
    </div>
</div>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
</footer>

</body>
</html>
