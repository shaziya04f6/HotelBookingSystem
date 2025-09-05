/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.hotel.servlets;

import jakarta.servlet.RequestDispatcher;
import java.sql.*;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class LoginServlet extends HttpServlet {

    

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String loginInput=request.getParameter("loginInput");
        String password=request.getParameter("password");
        
        System.out.println("Login attempt->loginInput:"+loginInput+"| password:"+password);
        try(Connection con=DBUtil.getConnection()){
            PreparedStatement ps=con.prepareStatement("SELECT id, username FROM users WHERE (username=? OR email=?) AND password=?");
            ps.setString(1, loginInput);
            ps.setString(2, loginInput);
            ps.setString(3, password);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                int userId=rs.getInt("id");
                String username=rs.getString("username");
                
                HttpSession session=request.getSession(true);
                session.setAttribute("userId", userId);
                session.setAttribute("username", username);
                response.sendRedirect("booking.jsp");
            }else{
                request.setAttribute("msg", "Invalid credentials");
                RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
                rd.forward(request, response);
            }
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
