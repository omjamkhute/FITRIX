<%-- 
    Document   : AdminDashboard
    Created on : Dec 28, 2026, 11:48:56 AM
    Author     : Asus
--%>

<%@page import="com.mycompany.fitrix.Admin"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<% Admin admin = (Admin) request.getAttribute("admin");%> 

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Admin Dashboard</title>
    </head>
    <body>
        <h1>Hello Admin!</h1>
        <div class="profile">



            <div class="user-details">

                <p><strong>Admin ID:</strong> <%=admin.getid()%></p>

                <p><strong>Name:</strong> <%=admin.getusername()%></p>

                <p><strong>Email:</strong> <%=admin.getemail()%></p>

                <p><strong>Mobile:</strong> <%=admin.getmobile()%></p>



            </div>
            <a href="EditAdminProfileServlet?id=<%=admin.getid()%>" class="btn">Update Profile</a>
            <a href="LogOutAdminProfileServlet?id=<%=admin.getid()%>"  onclick="return confirm('Are you sure you want to LogOut ?')">
                LogOut</a>
<!--                
                <a href="AddMember.jsp?id=<%=admin.getid()%>&username=<%=admin.getusername()%>" class="btn">
                    Add Member
                </a>
                    
                <a href="MemberDataServlet?id=<%=admin.getid()%>&username=<%=admin.getusername()%>" class="btn">
                     Members Log
                </a>      -->
                </body>
                </html>
