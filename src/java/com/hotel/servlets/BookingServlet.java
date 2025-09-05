/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.hotel.servlets;
import java.sql.*;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class BookingServlet extends HttpServlet {

    
    
   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
       String roomIdStr=request.getParameter("roomId");
        HttpSession session=request.getSession(false);
        if(session ==null || session.getAttribute("userId")==null){
            response.sendRedirect("login.jsp");
            return;
        }
        int userId=(Integer) session.getAttribute("userId");
        int roomId=Integer.parseInt(roomIdStr);
        
        try(Connection con=DBUtil.getConnection()){
            PreparedStatement ps=con.prepareStatement("INSERT INTO bookings(user_id, room_id)VALUES(?,?)");
            ps.setInt(1,userId);
            ps.setInt(2,roomId);
            ps.executeUpdate();
            PreparedStatement ps2=con.prepareStatement("UPDATE rooms SET status='Booked' WHERE id=?");
            ps2.setInt(1,roomId);
            ps2.executeUpdate();
            response.sendRedirect("success.jsp");
        }catch(Exception e){
            e.printStackTrace();
            response.getWriter().println("Error:"+e.getMessage());
        }
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
