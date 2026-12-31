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

/**
 *
 * @author Asus
 */
@WebServlet(name = "AdminLoginServlet", urlPatterns = {"/AdminLoginServlet"})
public class AdminLoginServlet extends HttpServlet {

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
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet AdminLoginServlet</title>");
            out.println("</head>");
            out.println("<body>");

            String mobile = request.getParameter("mobile");
            String password = request.getParameter("password");

            // Try to add http session 
            // Done Working time - 12:52 12/31/2026
            AdminDAO dao = new AdminDAO();
            Admin admin = dao.Login(mobile, password);

            if (admin != null) {
                HttpSession session = request.getSession();
                session.setAttribute("admin", admin);

                response.sendRedirect("MemberListServlet?id=" + admin.getid() + "&username=" + admin.getusername());
            } else {
                response.sendRedirect("AdminLogin.jsp");
            }

//            if (admin != null) {
//
//                HttpSession session = request.getSession();
//                session.setAttribute("admin", admin);
//                response.sendRedirect("AdminDashboard.jsp");
//
//            } else {
//
//                response.sendRedirect("AdminLogin.jsp");
//            }
            // here 
// working 12/31/2026            
//              AdminDAO dao = new AdminDAO();
//            Admin admin = dao.Login(mobile, password);
//
//            if (admin != null) {
//
//                request.setAttribute("admin", admin);
//
//                request.getRequestDispatcher("AdminDashboard.jsp")
//                        .forward(request, response);
//
//                return;
//
//            } else {
//
//                request.setAttribute("msg", "Invalid Username or Mobileno");
//
//                request.getRequestDispatcher("error.jsp")
//                        .forward(request, response);
//            
//            }
            out.println("<h1>Servlet AdminLoginServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
