<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Warehouse Login</title>
    <link rel="icon" href="images/VineBazaar logo.png">
    <style>
        body {
            margin: 0;
            padding: 0;
            background: 
            linear-gradient(rgba(0, 0, 0, 0.6), rgba(0, 0, 0, 0.6)),
            url("images/ware1.jpg") no-repeat center center fixed;
            background-size: cover;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            color: #fff;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .login-container {
    background-color: rgba(255, 255, 255, 0.2); /* More transparent */
    backdrop-filter: blur(0.5px); /* Frosted blur */
    -webkit-backdrop-filter: blur(10px); /* Safari support */
    padding: 30px 40px;
    border-radius: 15px;
    box-shadow: 0 6px 25px rgba(0, 0, 0, 0.4);
    width: 350px;
    color: #fff; /* White text looks cleaner with transparent background */
    border: 1px solid rgba(255, 255, 255, 0.3); /* Subtle border */
}


        .login-container h2 {
            text-align: center;
            margin-bottom: 25px;
            font-weight: bold;
        }

        label {
            font-weight: 600;
            color:#4B1248;
        }

        input[type="text"],
        input[type="password"] {
            width: 100%;
            padding: 10px;
            margin-top: 5px;
            margin-bottom: 20px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
        }

        input[type="submit"] {
            width: 100%;
            background-color: #4B1248;
            color: #fff;
            border: none;
            padding: 12px;
            border-radius: 6px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #360036;
        }

        .error-message {
            margin-top: 10px;
            color: #c40000;
            text-align: center;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="login-container">
        <h2>Warehouse Login</h2>

        <form action="warehouseLogin" method="post">
            <label>Username:</label><br>
            <input type="text" name="username" required><br>

            <label>Password:</label><br>
            <input type="password" name="password" required><br>

            <input type="submit" value="Login">
        </form>

        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <div class="error-message"><%= error %></div>
        <%
            }
        %>
    </div>
</body>
</html>
