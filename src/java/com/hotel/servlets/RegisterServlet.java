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


public class RegisterServlet extends HttpServlet {

    
    

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       String username=request.getParameter("username");
       String password=request.getParameter("password");
       String email=request.getParameter("email");
       try(Connection con=DBUtil.getConnection()){
           PreparedStatement ps=con.prepareStatement("INSERT INTO users(username,password,email) VALUES (?,?,?)");
           ps.setString(1, username);
           ps.setString(2, password);
           ps.setString(3, email);
           
           int row=ps.executeUpdate();
           if(row > 0){
               request.setAttribute("msg", "Registration successful.Please login.");
               RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
               rd.forward(request,response);
           }else{
               response.getWriter().println("Registration failed.");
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
