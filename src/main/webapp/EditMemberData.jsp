<%-- 
    Document   : EditMemberData
    Created on : Dec 31, 2026, 2:20:15 PM
    Author     : Asus
--%>

<%@page import="com.mycompany.fitrix.Member"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Member Data Page</title>
    </head>
    <body>

        <%
            Member member = (Member) request.getAttribute("member");
        %>
        <h1>Edit Member Details</h1>

        <form action="UpdateMemberDataServlet" method="post">

            <!-- Hidden primary key -->
            <input type="hidden" name="member_id" value="<%=member.getmember_id()%>">

            <div class="form-grid">

                <label>Member name
                    <input type="text" name="member_name" value="<%=member.getmember_name()%>" required>
                </label>

                <label>Mobile no
                    <input type="tel" name="member_mob" value="<%=member.getmember_mob()%>" pattern="[0-9]{10}" required>
                </label>

                <label>Start date
                    <input type="date" name="startdate" value="<%=member.getstartdate()%>" required>
                </label>

                <label>Expiry date
                    <input type="date" name="expdate" value="<%=member.getexpdate()%>" required>
                </label>

                <label>Payment (₹)
                    <input type="number" name="pay" value="<%=member.getpay()%>" min="0" required>
                </label>

                <label>Payment mode
                    <select name="pay_mode" required>
                        <option value="">-- Select --</option>
                        <option value="Cash" <%= member.getpay_mode().equals("Cash") ? "selected" : ""%>>Cash</option>
                        <option value="UPI" <%= member.getpay_mode().equals("UPI") ? "selected" : ""%>>UPI</option>
                        <option value="Card" <%= member.getpay_mode().equals("Card") ? "selected" : ""%>>Card</option>
                        <option value="Bank Transfer" <%= member.getpay_mode().equals("Bank Transfer") ? "selected" : ""%>>Bank Transfer</option>
                    </select>
                </label>

            </div>

            <div class="gender">
                <span>Gender:</span>

                <label>
                    <input type="radio" name="member_gender" value="Male"
                           <%= member.getmember_gender().equals("Male") ? "checked" : ""%>> Male
                </label>

                <label>
                    <input type="radio" name="member_gender" value="Female"
                           <%= member.getmember_gender().equals("Female") ? "checked" : ""%>> Female
                </label>

                <label>
                    <input type="radio" name="member_gender" value="Other"
                           <%= member.getmember_gender().equals("Other") ? "checked" : ""%>> Other
                </label>
            </div>

            <br>

            <input type="submit" value="Update Member Data">

        </form>
    </body>
</html>
