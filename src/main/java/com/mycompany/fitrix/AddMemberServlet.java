package com.mycompany.fitrix;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "AddMemberServlet", urlPatterns = {"/AddMemberServlet"})
public class AddMemberServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Home.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Member member = new Member();
        member.setmember_name(request.getParameter("member_name"));
        member.setmember_mob(request.getParameter("member_mob"));
        member.setmember_gender(request.getParameter("member_gender"));
        member.setstartdate(request.getParameter("startdate"));
        member.setexpdate(request.getParameter("expdate"));
        member.setpay(request.getParameter("pay"));
        member.setpay_mode(request.getParameter("pay_mode"));

        boolean result = new MemberDAO().saveMember(member);

        if (result) {
            response.sendRedirect("AllMemberServlet?msg=added");
        } else {
            response.sendRedirect("AddMember.jsp?error=1");
        }
    }

    @Override
    public String getServletInfo() {
        return "Add Member Servlet";
    }
}
