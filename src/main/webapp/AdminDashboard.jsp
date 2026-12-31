<%-- 
    Document   : AdminDashboard
    Created on : Dec 28, 2026, 11:48:56 AM
    Author     : Asus
--%>

<%@page import="java.util.List"%>
<%@page import="com.mycompany.fitrix.Member"%>
<%@page import="com.mycompany.fitrix.Admin"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Admin admin = (Admin) session.getAttribute("admin");

    if (admin == null) {
        response.sendRedirect("AdminLogin.jsp");
        return;
    }
%> 

<%
    List<Member> memberList = (List<Member>) request.getAttribute("memberList");
%>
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
            <a href="EditAdminProfileServlet?id=<%=admin.getid()%>" class="btn">Update Profile</a><hr>
            <a href="LogOutAdminProfileServlet?id=<%=admin.getid()%>"  onclick="return confirm('Are you sure you want to LogOut ?')">LogOut</a><hr>

            <a href="AddMember.jsp?id=<%=admin.getid()%>&username=<%=admin.getusername()%>" class="btn">Add Member</a><hr>
            
            <form action="SearchMemberServlet" method="get">
                <input type="hidden" name="id" value="<%=admin.getid()%>">
                <input type="text" name="keyword" placeholder="Search member by name" required>
                <button type="submit">Search</button>
            </form>
                <hr><hr>
            <h2>Your Members</h2>

            <table border="1" cellpadding="8">
                <thead>
                    <tr>
                        <th>Member ID</th>
                        <th>Name</th>
                        <th>Mobile</th>
                        <th>Gender</th>
                        <th>Start Date</th>
                        <th>Expiry Date</th>
                        <th>Payment</th>
                        <th>Mode</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>
                    <% if (memberList == null || memberList.isEmpty()) { %>
                    <tr><td colspan="9">No Members Found</td></tr>
                    <% } else {
                        for (Member m : memberList) {
                    %>

                    <tr>
                        <td><%= m.getmember_id()%></td>
                        <td><%= m.getmember_name()%></td>
                        <td><%= m.getmember_mob()%></td>
                        <td><%= m.getmember_gender()%></td>
                        <td><%= m.getstartdate()%></td>
                        <td><%= m.getexpdate()%></td>
                        <td>₹ <%= m.getpay()%></td>
                        <td><%= m.getpay_mode()%></td>

                        <td>
                            <a href="RemoveMemberServlet?member_id=<%=m.getmember_id()%>&id=<%=admin.getid()%>"
                               onclick="return confirm('Remove member permanently?')">Remove</a>
                            |
                            <a href="EditMemberDataServlet?member_id=<%=m.getmember_id()%>">Update</a>
                        </td>
                    </tr>

                    <% }
                        }%>
                </tbody>
            </table>

    </body>
</html>
