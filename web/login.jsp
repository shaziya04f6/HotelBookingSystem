<%-- 
    Document   : login
    Created on : 5 Sept 2025, 2:18:34 pm
    Author     : syed.shaziya
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <h2>Login</h2>
        <!--show message if present-->
        <% String msg=(String) request.getAttribute("msg");
        if(msg != null){ %>
        <p style="color:green;"><%= msg %></p>
            <% } %>
        <form action="LoginServlet" method="post">
            Username or Email:<input type="text" name="loginInput" required><br><br>
            Password:<input type="password" name="password" required><br><br>
            <input type="submit" value="Login">
        </form>
        <p>New user? <a href="register.jsp">Register</a></p>
    </body>
</html>
