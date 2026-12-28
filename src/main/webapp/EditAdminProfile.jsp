<%-- 
    Document   : EditAdminProfile
    Created on : Dec 28, 2026, 12:15:28 PM
    Author     : Asus
--%>

<%@page import="com.mycompany.fitrix.Admin"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Admin Profile</title>
    </head>
    <body>
         <%Admin a = (Admin) request.getAttribute("admin");%>
           <h2>Update Profile</h2>
           
          <form action="UpdateAdminProfileServlet" method="post" >

            <input type="hidden" name="id" value="<%=a.getid()%>">
            
            Admin name:<br><input type="text" name="username" value="<%=a.getusername()%>"><br><br>
             Mobile:<br><input type="text" name="mobile" value="<%=a.getmobile()%>"><br><br>       
            Email:<br><input type="text" name="email" value="<%=a.getemail()%>"><br><br><!-- comment -->
            Password:<br><input type="text" name="password" value="<%=a.getpassword()%>"><br><br><!-- comment -->
            <input type="submit" value="Update Profile"></form>

    </body>
</html>
