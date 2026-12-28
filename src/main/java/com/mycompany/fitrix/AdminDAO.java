/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fitrix;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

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

    // Admin login
    public Admin Login(String mobile, String password) {
        Admin admin = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from admin where mobile=? and password=?");

            ps.setString(1, mobile);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                admin = new Admin();
                admin.setid(rs.getInt("id"));
                admin.setusername(rs.getString("username"));
                admin.setmobile(rs.getString("mobile"));
                admin.setemail(rs.getString("email"));
                admin.setpassword(rs.getString("password"));

            }
            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return admin;
    }

    // get admin by id
    public Admin getAdminById(int id) {
        Admin admin = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from admin where id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                admin = new Admin();

                admin.setid(rs.getInt("id"));
                admin.setusername(rs.getString("username"));
                admin.setmobile(rs.getString("mobile"));
                admin.setemail(rs.getString("email"));
                admin.setpassword(rs.getString("password"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return admin;
    }

    // update Admin info
    public boolean updateAdmin(Admin a) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("update admin set username=?, mobile=?, email=?, password=?  where id=?");

            ps.setString(1, a.getusername());
            ps.setString(2, a.getmobile());
            ps.setString(3, a.getemail());
            ps.setString(4, a.getpassword());
// 
            ps.setInt(7, a.getid());
            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Delete Account
    public boolean deleteAdmin(int id) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("delete from admin where id=?");
            ps.setInt(1, id);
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
