/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.fitrix;

/**
 *
 * @author Asus
 */
public class Admin {
    public int id;
    public String username;
    public String mobile;
    public String email;
    public String password;
    
    public Admin(){
        
    }
    // id
     public void setid(int id) {
        this.id = id;
    }

    public int getid() {
        return id;
    }
    // 1 username --------------------------
    public void setusername(String username) {
        this.username = username;
    }

    public String getusername() {
        return username;
    }
    //------------------------------
    // 2 mobile-----------------------
    public void setmobile(String mobile) {
        this.mobile = mobile;
    }

    public String getmobile() {
        return mobile;
    }
    //------------------------------
    // 3 email------------------------
    public void setemail(String email) {
        this.email = email;
    }

    public String getemail() {
        return email;
    }
    //-----------------------------
    //4 pass------------------------
    public void setpassword(String password) {
        this.password = password;
    }

    public String getpassword() {
        return password;
    }
}
