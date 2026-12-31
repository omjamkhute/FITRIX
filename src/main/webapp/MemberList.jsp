<%-- 
    Document   : MemberList
    Created on : Dec 31, 2026, 1:26:48 PM
    Author     : Asus
--%>

<%@page import="java.util.List"%>
<%@page import="com.mycompany.fitrix.Member"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Member List</title>
    </head>
    <body>
        <%
            List<Member> memberList = (List<Member>) request.getAttribute("member");
        %>

        <h2>My Members Details</h2>

        <table border="1" cellpadding="8">
            <thead>
                <tr>
                    <th>Member ID</th>
                    <th>Member Name</th>
                    <th>Mobile</th>
                    <th>Gender</th>
                    <th>Start Date</th>
                    <th>Expiry Date</th>
                    <th>Payment</th>
                    <th>Payment Mode</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>

                <% if (memberList == null || memberList.isEmpty()) { %>

                <tr>
                    <td colspan="8">No Members Found</td>
                </tr>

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
                        <a href="RemoveMemberServlet?member_id=<%=m.getmember_id()%>&id=<%=m.getid()%>"
                           onclick="return confirm('Are you sure you want to Remove Member Permently?')">
                            Remove
                        </a>
                    
                            |

                            <a href="EditMemberDataServlet?member_id=<%=m.getmember_id()%>">
                                Update
                            </a>
                    </td>
                </tr>

                <%  }
                    }
                %>

            </tbody>
        </table>

    </body>
</html>