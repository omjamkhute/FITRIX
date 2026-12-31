<%-- 
    Document   : AddMember
    Created on : Dec 24, 2026, 8:11:04 PM
    Author     : Asus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    String username = request.getParameter("username");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>AddMember Page</title>
    </head>
    <body>
        <form action="AddMemberServlet" method="POST">

            <input type="hidden" name="id" value="<%=id %>">
            <input type="hidden" name="username" value="<%=username%>">

            <div class="form-grid">
                <label>Member name
                    <input type="text" name="member_name" required>
                </label>

                <label>Mobile no
                    <input type="tel" name="member_mob" pattern="[0-9]{10}" required>
                </label>

                <label>Start date
                    <input type="date" name="startdate" required>
                </label>

                <label>Expiry date
                    <input type="date" name="expdate" required>
                </label>

                <label>Payment (₹)
                    <input type="number" name="pay" min="0" required>
                </label>

                <label>Payment mode
                    <select name="pay_mode" required>
                        <option value="">-- Select --</option>
                        <option value="Cash">Cash</option>
                        <option value="UPI">UPI</option>
                        <option value="Card">Card</option>
                        <option value="Bank Transfer">Bank Transfer</option>
                    </select>
                </label>
            </div>

            <div class="gender">
                <span>Gender:</span>
                <label><input type="radio" name="member_gender" value="Male" required> Male</label>
                <label><input type="radio" name="member_gender" value="Female"> Female</label>
                <label><input type="radio" name="member_gender" value="Other"> Other</label>
            </div>

            <div class="form-actions">
                <button type="submit">Add Member</button>
                <button type="reset">Clear</button>
            </div>
        </form>
    </body>
</html>
