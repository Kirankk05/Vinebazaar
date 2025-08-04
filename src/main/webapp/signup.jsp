<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sign Up - VineBazaar</title>
    <link rel="stylesheet" href="css/vinebazaar.css">
    <link rel="stylesheet" href="css/auth.css">
    <link rel="icon" href="images/VineBazaar logo.png">
    <script>
        function validateForm() {
            const password = document.getElementById("password").value;
            const confirmPassword = document.getElementById("confirmPassword").value;
            const errorMsg = document.getElementById("error-msg");

            if (password !== confirmPassword) {
                errorMsg.style.display = "block";
                return false;
            }

            errorMsg.style.display = "none";
            return true;
        }
    </script>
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
    <h2>Create a New Account</h2>

    <form action="signup" method="post" onsubmit="return validateForm()">
        <label for="name">Full Name</label>
        <input type="text" id="name" name="name" required>

        <label for="phone">Phone Number</label>
        <input type="text" id="phone" name="phone" required>

        <label for="password">Password</label>
        <input type="password" id="password" name="password" required>

        <label for="confirmPassword">Re-enter Password</label>
        <input type="password" id="confirmPassword" name="confirmPassword" required>

        <div id="error-msg" style="color:red; display:none; margin-bottom:10px;">
            Passwords do not match. Please try again.
        </div>

        <label for="village">Village</label>
        <input type="text" id="village" name="village" required>

        <input type="submit" value="Sign Up">
    </form>

    <div class="signup-link">
        Already have an account? <a href="login.jsp">Login</a>
    </div>
</div>

<footer>
    &copy; 2025 VineBazaar. All rights reserved.
</footer>

</body>
</html>
