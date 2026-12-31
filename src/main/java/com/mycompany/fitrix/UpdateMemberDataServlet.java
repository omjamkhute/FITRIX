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
import java.util.List;

/**
 *
 * @author Asus
 */
@WebServlet(name = "UpdateMemberDataServlet", urlPatterns = {"/UpdateMemberDataServlet"})
public class UpdateMemberDataServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       // Read updated values from form
        Member member = new Member();

        member.setmember_id(Integer.parseInt(request.getParameter("member_id")));
        member.setmember_name(request.getParameter("member_name"));
        member.setmember_mob(request.getParameter("member_mob"));
        member.setmember_gender(request.getParameter("member_gender"));
        member.setstartdate(request.getParameter("startdate"));
        member.setexpdate(request.getParameter("expdate"));
        member.setpay(request.getParameter("pay"));
        member.setpay_mode(request.getParameter("pay_mode"));

        // DAO update
        MemberDAO dao = new MemberDAO();
        dao.updateMember(member);

        // Reload updated member list for that admin
        Member saved = dao.getMemberId(member.getmember_id());
        List<Member> list = dao.getMemberByAdminId(saved.getid());

        // Send updated list to JSP
        request.setAttribute("member", list);
        request.setAttribute("username", saved.getusername());

        request.getRequestDispatcher("MemberList.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}