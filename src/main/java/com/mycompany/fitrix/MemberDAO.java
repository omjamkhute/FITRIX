/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fitrix;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Asus
 */
public class MemberDAO {

    public boolean saveMember(Member m) {
        boolean status = false;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "insert into member(member_name, member_mob, member_gender, startdate, expdate, pay, pay_mode)values(?, ?, ?, ?, ?, ?, ?)");
//                    
            ps.setString(1, m.getmember_name());
            ps.setString(2, m.getmember_mob());
            ps.setString(3, m.getmember_gender());
            ps.setString(4, m.getstartdate());
            ps.setString(5, m.getexpdate());
            ps.setString(6, m.getpay());
            ps.setString(7, m.getpay_mode());

            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;

    }
    // delete member
    public boolean deleteMember(int member_id) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("delete from member where member_id=?");
            ps.setInt(1, member_id);
            int i = ps.executeUpdate();
            if (i > 0) {
                status = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
    // get  all member 
     public List<Member> getAllMember() {
        List<Member> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from member");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Member m = new Member();
                m.setmember_id(rs.getInt("member_id"));
                
                m.setmember_name(rs.getString("member_name"));
                m.setmember_mob(rs.getString("member_mob"));
                m.setmember_gender(rs.getString("member_gender"));
                m.setstartdate(rs.getString("startdate"));
                m.setexpdate(rs.getString("expdate"));
                m.setpay(rs.getString("pay"));
                m.setpay_mode(rs.getString("pay_mode"));
                               
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
}
