/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel.servlets;
import java.sql.*;
public class DBUtil {
    private static final String URL="jdbc:mysql://localhost:3306/hotel_db";
    private static final String USER="root";
    private static final String PASSWORD="rjss@_123456";
    public static Connection getConnection()throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
