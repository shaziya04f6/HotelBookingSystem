<%-- 
    Document   : booking
    Created on : 5 Sept 2025, 2:32:52 pm
    Author     : syed.shaziya
--%>
<%@ page import="java.sql.*" %>
  <%@ page import="com.hotel.servlets.DBUtil" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%
    Integer userId=(Integer) session.getAttribute("userId");
    if(userId == null){
    response.sendRedirect("login.jsp");
    return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Booking Rooms</title>
    </head>
    <body>
        
        <h2>Available Rooms (Logged in as <%= session.getAttribute("username") %></b>)</h2>
        <form action="BookingServlet" method="post">
            <select name="roomId">
                <%
                    try(Connection con=DBUtil.getConnection()){
                    Statement st=con.createStatement();
                    ResultSet rs=st.executeQuery("SELECT * FROM rooms WHERE status='Available'");
                    while(rs.next()){
                    %>
                    <option value="<%=rs.getInt("id")%>">
                        Room <%=rs.getString("room_number") %> - <%=rs.getString("type")%> - RS.<%=rs.getDouble("price") %>
                    </option>
                    <%
                    }
                    }catch(Exception e){
                      out.println("Error:"+e.getMessage());
                        }
                    %>
            </select>
            <br><br>
            <input type="submit" value="Book Room">
        </form>
    </body>
</html>
