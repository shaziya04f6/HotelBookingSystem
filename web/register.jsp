<%-- 
    Document   : register
    Created on : 5 Sept 2025, 1:08:33 pm
    Author     : syed.shaziya
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Register Page</title>
    </head>
    <body>
        <h2>Register</h2>
        <form action="RegisterServlet" method="post">
            Username:<input type="text" name="username" required><br><br>
            Password:<input type="password" name="password" required><br><br>
            Email:<input type="email" name="email"><br><br>
            <input type="submit" value="Register">
        </form>
        <p><a href="login.jsp">Already registered?Login</a></p>
    </body>
</html>
