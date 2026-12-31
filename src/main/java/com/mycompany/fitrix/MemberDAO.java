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
                    "INSERT INTO member(member_name, member_mob, member_gender, startdate, expdate, pay, pay_mode, id, username ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

//            "INSERT INTO lostitem(id, itemname, itemtype, description, lostloc, lostdate, contactnumber, file) VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
//            );
//            
            ps.setString(1, m.getmember_name());
            ps.setString(2, m.getmember_mob());
            ps.setString(3, m.getmember_gender());
            ps.setString(4, m.getstartdate());
            ps.setString(5, m.getexpdate());
            ps.setString(6, m.getpay());
            ps.setString(7, m.getpay_mode());
            ps.setInt(8, m.getid());
            ps.setString(9, m.getusername());

            int i = ps.executeUpdate();

            if (i > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // get member by admin id
    public List<Member> getMemberByAdminId(int id) {
        List<Member> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from member where id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Member member = new Member();

                member.setmember_id(rs.getInt("member_id"));
                member.setmember_name(rs.getString("member_name"));
                member.setmember_mob(rs.getString("member_mob"));
                member.setmember_gender(rs.getString("member_gender"));
                member.setstartdate(rs.getString("startdate"));
                member.setexpdate(rs.getString("expdate"));
                member.setpay(rs.getString("pay"));
                member.setpay_mode(rs.getString("pay_mode"));
                member.setid(rs.getInt("id"));
                member.setusername(rs.getString("username"));

                list.add(member);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;

    }
    // remove members

    public boolean removeMember(int member_id, int id) {

        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM member WHERE member_id=? AND id=?"
            );

            ps.setInt(1, member_id);
            ps.setInt(2, id);

            int i = ps.executeUpdate();

            if (i > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;

    }

    // get member data by id
    public Member getMemberId(int member_id) {
        Member member = null;
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement("SELECT * FROM member  WHERE member_id = ?")) {

            ps.setInt(1, member_id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                member = new Member();
                member.setmember_id(rs.getInt("member_id"));
                member.setmember_name(rs.getString("member_name"));
                member.setmember_mob(rs.getString("member_mob"));
                member.setmember_gender(rs.getString("member_gender"));
                member.setstartdate(rs.getString("startdate"));
                member.setexpdate(rs.getString("expdate"));
                member.setpay(rs.getString("pay"));
                member.setpay_mode(rs.getString("pay_mode"));
                member.setid(rs.getInt("id"));
                member.setusername(rs.getString("username"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return member;
    }

    // update profile of Member
    public void updateMember(Member m) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE member SET member_name=?, member_mob=?, member_gender=?, startdate=?, expdate=?, pay=?, pay_mode=? WHERE member_id=?"
            );

            ps.setString(1, m.getmember_name());
            ps.setString(2, m.getmember_mob());
            ps.setString(3, m.getmember_gender());
            ps.setString(4, m.getstartdate());
            ps.setString(5, m.getexpdate());
            ps.setString(6, m.getpay());
            ps.setString(7, m.getpay_mode());
            ps.setInt(8, m.getmember_id());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    //
    public List<Member> searchMemberByName(int id, String keyword) {
    List<Member> list = new ArrayList<>();

    try {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM member WHERE id=? AND member_name LIKE ?"
        );

        ps.setInt(1, id);
        ps.setString(2, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Member member = new Member();

            member.setmember_id(rs.getInt("member_id"));
            member.setmember_name(rs.getString("member_name"));
            member.setmember_mob(rs.getString("member_mob"));
            member.setmember_gender(rs.getString("member_gender"));
            member.setstartdate(rs.getString("startdate"));
            member.setexpdate(rs.getString("expdate"));
            member.setpay(rs.getString("pay"));
            member.setpay_mode(rs.getString("pay_mode"));
            member.setid(rs.getInt("id"));
            member.setusername(rs.getString("username"));

            list.add(member);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}
}
