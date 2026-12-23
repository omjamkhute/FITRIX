<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.time.LocalDate"%>
<%@page import="java.time.temporal.ChronoUnit"%>
<%@page import="java.util.List"%>
<%@page import="com.mycompany.fitrix.Member"%>
<%@page import="com.mycompany.fitrix.Admin"%>
<%!
    // Days left until expiry, or null if there is no date
    private Long daysLeft(String end) {
        if (end == null || end.isEmpty()) {
            return null;
        }
        return ChronoUnit.DAYS.between(LocalDate.now(), LocalDate.parse(end));
    }

    // Stops typed text from being treated as HTML
    private String safe(Object value) {
        if (value == null) {
            return "";
        }
        return value.toString().replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    Admin admin = (Admin) session.getAttribute("admin");
    if (admin == null) {
        response.sendRedirect("AdminLogin.jsp");
        return;
    }

    List<Member> list = (List<Member>) request.getAttribute("members");
    if (list == null) {
        response.sendRedirect("AllMemberServlet");
        return;
    }

    int active = 0, soon = 0, expired = 0;
    for (Member m : list) {
        Long d = daysLeft(m.getexpdate());
        if (d == null) {
            continue;
        }
        if (d < 0) {
            expired++;
        } else if (d <= 7) {
            soon++;
        } else {
            active++;
        }
    }
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>FITRIX | Admin Dashboard</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admindashboard.css?v=2">
        <script src="https://kit.fontawesome.com/e0f049f026.js" crossorigin="anonymous"></script>
    </head>
    <body>

        <header class="site-header">
            <nav class="navbar" aria-label="Main navigation">
                <a class="brand" href="Home.html">
                    <i class="fa-solid fa-dumbbell"></i>
                    <span>FITRIX</span>
                </a>
                <div class="nav-links">
                    <a href="Home.html">Home</a>
                    <a href="aboutus.html">About Us</a>
                    <a href="Contact.html">Contact</a>
                    <a href="Register.html">Register</a>
                    <a class="nav-login" href="LogoutServlet">Log Out</a>
                </div>
            </nav>
        </header>

        <main class="dashboard">
            <p class="eyebrow">ADMIN DASHBOARD</p>
            <h1>Welcome, <span><%= safe(admin.getusername()) %></span></h1>
            <section class="panel admin-info">
                <div><small>Admin ID</small><%= safe(admin.getid()) %></div>
                <div><small>Name</small><%= safe(admin.getusername()) %></div>
                <div><small>Mobile</small><%= safe(admin.getmobile()) %></div>
                <div><small>Email</small><%= safe(admin.getemail()) %></div>
            </section>

            <% if ("added".equals(request.getParameter("msg"))) { %>
            <p class="alert">Member added successfully.</p>
            <% } %>

            <section class="stats">
                <div class="stat"><span>Total members</span><strong><%= list.size() %></strong></div>
                <div class="stat green"><span>Active</span><strong><%= active %></strong></div>
                <div class="stat yellow"><span>Expiring in 7 days</span><strong><%= soon %></strong></div>
                <div class="stat red"><span>Expired</span><strong><%= expired %></strong></div>
            </section>

            <section class="panel" id="add-member">
                <h2>Add Member</h2>
                <form action="AddMemberServlet" method="POST">
                    <div class="form-grid">
                        <label>Member name
                            <input type="text" name="member_name" required>
                        </label>
                        <label>Mobile no
                            <input type="tel" name="member_mob" pattern="[0-9]{10}" title="Enter 10 digits" required>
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
                        <button type="submit" class="button button-primary">
                            <i class="fa-solid fa-user-plus"></i> Add Member
                        </button>
                        <button type="reset" class="button button-secondary">Clear</button>
                    </div>
                </form>
            </section>

            <section class="panel">
                <h2>Members</h2>
                <div class="table-wrap">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Mobile</th>
                                <th>Gender</th>
                                <th>Start Date</th>
                                <th>Expiry Date</th>
                                <th>Status</th>
                                <th>Payment</th>
                                <th>Mode</th>
                                <th>Remove</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% if (list.isEmpty()) { %>
                            <tr><td colspan="10">No members yet. Add your first member above.</td></tr>
                            <% } %>
                            <%
                                for (Member m : list) {
                                    Long days = daysLeft(m.getexpdate());
                                    String text = "No date";
                                    String status = "none";

                                    if (days != null) {
                                        if (days < 0) {
                                            text = "Expired " + (-days) + " days ago";
                                            status = "red";
                                        } else if (days <= 7) {
                                            text = (days == 0) ? "Expires today" : days + " days left";
                                            status = "yellow";
                                        } else {
                                            text = days + " days left";
                                            status = "green";
                                        }
                                    }
                            %>
                            <tr>
                                <td><%= m.getmember_id() %></td>
                                <td><%= safe(m.getmember_name()) %></td>
                                <td><%= safe(m.getmember_mob()) %></td>
                                <td><%= safe(m.getmember_gender()) %></td>
                                <td><%= safe(m.getstartdate()) %></td>
                                <td><%= safe(m.getexpdate()) %></td>
                                <td class="status <%= status %>"><span class="dot"></span><%= text %></td>
                                <td>₹<%= safe(m.getpay()) %></td>
                                <td><%= safe(m.getpay_mode()) %></td>
                                <td><a class="delete" href="DeleteMemberServlet?id=<%= m.getmember_id() %>"
                                       onclick="return confirm('Admin, are you sure you want to cancel the membership ?')"><i class="fa-solid fa-person-circle-xmark"></i></a></td>
                            </tr>
                            <%
                                }
                            %>
                        </tbody>
                    </table>
                </div>
            </section>
        </main>


    </body>
</html>
