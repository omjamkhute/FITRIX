
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Login | FITRIX Gym Management</title>

    <link rel="stylesheet" href="css/adminlogin.css">

    <script src="https://kit.fontawesome.com/e0f049f026.js"
            crossorigin="anonymous"></script>
</head>

<body>

    <!-- Header -->
    <header class="site-header">
        <nav class="navbar" aria-label="Main navigation">

            <a class="brand" href="Home.html">
                <i class="fa-solid fa-dumbbell"></i>
                <span>FITRIX</span>
            </a>

            <div class="nav-links">
                <a href="Home.html">Home</a>
                <a href="About.html">About Us</a>
                <a href="Contact.html">Contact</a>
                <a href="Register.html">Register</a>

                <a class="nav-login current-page" href="AdminLogin.jsp">
                    <i class="fa-solid fa-user-lock"></i>
                    Admin Login
                </a>
            </div>

        </nav>
    </header>

    <!-- Main Section -->
    <main>

        <section class="login-section">

            <!-- Left Introduction -->
            <div class="login-intro">

                <p class="eyebrow">
                    <i class="fa-solid fa-bolt"></i>
                    WELCOME BACK
                </p>

                <h1>
                    Manage your gym
                    <span>with confidence.</span>
                </h1>

                <p class="intro-description">
                    Access your FITRIX administrator dashboard
                    and manage your gym activities, members
                    and operations from one place.
                </p>

                <div class="login-note">

                    <div class="note-icon">
                        <i class="fa-solid fa-shield-halved"></i>
                    </div>

                    <div>
                        <h2>Administrator Access</h2>
                        <p>
                            Secure login exclusively for registered
                            gym owners and administrators.
                        </p>
                    </div>

                </div>

            </div>

            <!-- Login Form ------------------------------------------->
            <form class="login-form"
                  action="adminlogincontroller"
                  method="post">

                <div class="form-heading">

                    <p class="eyebrow">ADMIN PORTAL</p>

                    <h2>Admin Login</h2>

                    <p>
                        Enter your credentials to access your account.
                    </p>

                </div>

                <!-- Success Message -->
                <%
                    String success = (String) session.getAttribute("success");

                    if (success != null) {
                %>
                    <div class="success-message">
                        <i class="fa-solid fa-circle-check"></i>
                        <%= success %>
                    </div>
                <%
                        session.removeAttribute("success");
                    }
                %>

                <!-- Error Message -->
                <%
                    String error = (String) session.getAttribute("error");

                    if (error != null) {
                %>
                    <div class="error-message">
                        <i class="fa-solid fa-circle-exclamation"></i>
                        <%= error %>
                    </div>
                <%
                        session.removeAttribute("error");
                    }
                %>

                <!-- Mobile -->
                <div class="form-group">

                    <label for="mobile">Mobile No</label>

                    <div class="input-wrapper">

                        <i class="fa-solid fa-user"></i>

                        <input
                            type="tel"
                            id="mobile"
                            name="mobile"
                            placeholder="Enter your Mobile"
                            autocomplete="mobile"
                            required>

                    </div>

                </div>

                <!-- Password -->
                <div class="form-group">

                    <label for="password">Password</label>

                    <div class="input-wrapper">

                        <i class="fa-solid fa-lock"></i>

                        <input
                            type="password"
                            id="password"
                            name="password"
                            placeholder="Enter your password"
                            autocomplete="current-password"
                            required>

                        <button type="button"
                                class="toggle-password"
                                id="togglePassword"
                                aria-label="Show password">

                            <i class="fa-solid fa-eye"></i>

                        </button>

                    </div>

                </div>

                <!-- Submit -->
                <button class="button button-primary" type="submit">

                    Login to Dashboard

                    <i class="fa-solid fa-arrow-right"></i>

                </button>

                <p class="register-link">
                    Don't have an admin account?
                    <a href="Register.html">Register Now</a>
                </p>

            </form>

        </section>

    </main>

    <!-- Footer -->
    <footer class="footer">

        <a class="footer-brand" href="Home.html">FITRIX</a>

        <p>Gym management made simpler.</p>

        <p class="credit">
            Developed by <strong>Om U Jamkhute</strong>
        </p>

        <p class="copyright">
            &copy; 2025 FITRIX. All rights reserved.
        </p>

    </footer>

    <!-- Password Toggle -->
    <script>

        const togglePassword =
            document.getElementById("togglePassword");

        const password =
            document.getElementById("password");

        togglePassword.addEventListener("click", function () {

            const isPassword = password.type === "password";

            password.type = isPassword ? "text" : "password";

            this.innerHTML = isPassword
                ? '<i class="fa-solid fa-eye-slash"></i>'
                : '<i class="fa-solid fa-eye"></i>';

            this.setAttribute(
                "aria-label",
                isPassword ? "Hide password" : "Show password"
            );

        });

    </script>

</body>
</html>
