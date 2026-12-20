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
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "AdminRegisterServlet",
        urlPatterns = {"/AdminRegisterServlet"})

public class AdminRegisterServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {

            String username = request.getParameter("username");
            String mobile = request.getParameter("mobile");
            String email = request.getParameter("email");
            String password = request.getParameter("password");

            Admin admin = new Admin();

            admin.setusername(username);
            admin.setmobile(mobile);
            admin.setemail(email);
            admin.setpassword(password);

            AdminDAO dao = new AdminDAO();

            boolean result = dao.saveAdmin(admin);

            HttpSession session = request.getSession();

            if (result) {

                session.setAttribute("username", username);

                session.setAttribute("success",
                        "Registration Successful! Please Login.");

                response.sendRedirect("AdminLogin.jsp");

            } else {

                session.setAttribute("error",
                        "Registration Failed! Please Try Again.");

                response.sendRedirect("Register.jsp");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("AdminRegister.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Admin Registration Servlet";
    }
}
