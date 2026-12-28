/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.fitrix;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import static java.lang.System.out;

/**
 *
 * @author Asus
 */
@WebServlet(name = "AddMemberServlet", urlPatterns = {"/AddMemberServlet"})
public class AddMemberServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String username = request.getParameter("username");

        String member_name = request.getParameter("member_name");
        String member_mob = request.getParameter("member_mob");
        String member_gender = request.getParameter("member_gender");
        String startdate = request.getParameter("startdate");
        String expdate = request.getParameter("expdate");
        String pay = request.getParameter("pay");
        String pay_mode = request.getParameter("pay_mode");

        Member member = new Member();
        member.setmember_name(member_name);
        member.setmember_mob(member_mob);
        member.setmember_gender(member_gender);
        member.setstartdate(startdate);
        member.setexpdate(expdate);
        member.setpay(pay);
        member.setpay_mode(pay_mode);
        member.setid(id);
        member.setusername(username);

        MemberDAO dao = new MemberDAO();
        boolean status = dao.saveMember(member);

        if (status) {
            AdminDAO adminDao = new AdminDAO();
            Admin admin = adminDao.getAdminById(id);

            request.setAttribute("admin", admin);
            request.setAttribute("msg", "Member Registered Successfully");

            request.getRequestDispatcher("AdminDashboard.jsp")
                   .forward(request, response);

        } else {
            response.sendRedirect("AddMember.jsp?id=" + id + "&username=" + username);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET method is not supported.");
    }
}