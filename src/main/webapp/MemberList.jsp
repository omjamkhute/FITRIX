<%-- 
    Document   : MemberList
    Created on : Dec 24, 2026, 1:35:13 AM
    Author     : Asus
--%>

<%@page import="java.util.List"%>
<%@page import="com.mycompany.fitrix.Member"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>All Members Page</title>
    </head>
    <body>
        <% List<Member> list = (List<Member>) request.getAttribute("members"); %>
        
        <h1>Member add success ful</h1>
          <table border="1">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Member Name</th>
                   
                  <th>Mobile</th>
                    <th>Gender</th>
                    <th>Start Date</th>
                    <th>Expiry Date</th>
                    <th>Payment</th>
                    <th>Payment Mode</th>
                    <th>Action</th>
                </tr>
                <% for (Member m : list) {
                %>
                <tr>
                    <td><%=m.getmember_id()%></td>
                    
                    <td><%=m.getmember_name()%></td>
                    <td><%=m.getmember_mob()%></td>
                    <td><%=m.getmember_gender()%></td>
                    <td><%=m.getstartdate()%></td>
                    <td><%=m.getexpdate()%></td>
                    <td><%=m.getpay()%></td>
                    <td><%=m.getpay_mode()%></td>
                    <td><a href="DeleteServlet?id=<%=m.getmember_id()%>" onclick="return confirm("Are you sure ?")">Delete</a></td>
                </tr> 

            </thead>
            <tbody>
                <%
                }
%>
        </table>
    </body>
</html>
