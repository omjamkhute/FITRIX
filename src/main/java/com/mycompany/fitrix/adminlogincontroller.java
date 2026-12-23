/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.fitrix;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "adminlogincontroller",
            urlPatterns = {"/adminlogincontroller"})

public class adminlogincontroller extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String mobile = request.getParameter("mobile");
        String password = request.getParameter("password");

        AdminDAO dao = new AdminDAO();
        Admin admin = dao.Login(mobile, password);

        if (admin != null) {

            HttpSession session = request.getSession(true);

            session.setAttribute("admin", admin);
            session.setAttribute("mobile", mobile);

            response.sendRedirect(
                request.getContextPath() + "/AdminDashboard.jsp"
            );

        } else {

            request.setAttribute("msg",
                "Invalid Mobile Number or Password");

            request.getRequestDispatcher("error.jsp")
                   .forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
            request.getContextPath() + "/Home.html"
        );
    }
}
