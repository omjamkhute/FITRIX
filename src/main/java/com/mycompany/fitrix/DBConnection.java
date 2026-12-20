/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fitrix;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Asus
 */
public class DBConnection {
   
    private static Connection con;
public static Connection getConnection(){
    try{
//        register driver class ,forname - used to connect with any class 
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/fitrixdb","root","admin");
        
    }
    catch(Exception e){
        e.printStackTrace();
    }
    return con;
} 
}


