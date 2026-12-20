/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fitrix;

import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author Asus
 */
public class AdminDAO {
    public boolean saveAdmin(Admin a) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "insert into admin(username, mobile, email, password)values(?,?,?,?)");
//                    
            ps.setString(1, a.getusername());
            ps.setString(2, a.getmobile());
            ps.setString(3, a.getemail());
            ps.setString(4, a.getpassword());
            

            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;

    }
}
