/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fitrix;

/**
 *
 * @author Asus
 */
public class Member {

    public int member_id;
    public String member_name;
    public String member_mob;
    public String member_gender;
    public String startdate;
    public String expdate;
    public String pay;
    public String pay_mode;

    public Member() {

    }

    // 0 id
    public void setmember_id(int member_id) {
        this.member_id = member_id;
    }

    public int getmember_id() {
        return member_id;
    }

    // 1 name
    public void setmember_name(String member_name) {
        this.member_name = member_name;
    }

    public String getmember_name() {
        return member_name;
    }

    // 2 Mob
    public void setmember_mob(String member_mob) {
        this.member_mob = member_mob;
    }

    public String getmember_mob() {
        return member_mob;
    }

    // 3 member_gender
    public void setmember_gender(String member_gender) {
        this.member_gender = member_gender;
    }

    public String getmember_gender() {
        return member_gender;
    }

    // 4 startdate
    public void setstartdate(String startdate) {
        this.startdate = startdate;
    }

    public String getstartdate() {
        return startdate;
    }

    // 5 expdate
    public void setexpdate(String expdate) {
        this.expdate = expdate;
    }

    public String getexpdate() {
        return expdate;
    }

    // payment
    public void setpay(String pay) {
        this.pay = pay;
    }

    public String getpay() {
        return pay;
    }

    // pay mode
    public void setpay_mode(String pay_mode) {
        this.pay_mode = pay_mode;
    }

    public String getpay_mode() {
        return pay_mode;
    }
}
