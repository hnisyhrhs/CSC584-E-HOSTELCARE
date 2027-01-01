<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Student Registration - E-HostelCare</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body class="auth-page">

    <header class="auth-header">

        <a class="auth-brand" href="login.jsp">

            <img src="img/logo.jpg.jpeg"
                 alt="E-HostelCare"
                 width="48"
                 height="48">

            <span class="auth-brand-text">
                <span class="auth-brand-name">E-HostelCare</span>
                <span class="auth-brand-tagline">
                    Hostel Maintenance &amp; Repair System
                </span>
            </span>

        </a>

        <nav class="auth-nav" aria-label="Main navigation">
            <a href="login.jsp">Login</a>
            <a class="active" href="register.jsp" aria-current="page">
                Register
            </a>
        </nav>

    </header>

    <main class="auth-layout">

        <div class="auth-content">

            <section class="auth-welcome" aria-labelledby="welcome-title">

                <h2 id="welcome-title">New Here?</h2>

                <p>
                    <span class="highlight">Get Started</span>
                    by creating your student account to report and track
                    hostel issues.
                </p>

            </section>

            <section class="auth-card" aria-labelledby="registration-title">

                <p class="auth-label">STUDENT REGISTRATION</p>

                <h2 id="registration-title">
                    Create Your Student Account
                </h2>

                <% if ("empty".equals(request.getParameter("status"))) { %>

                    <p class="error-message">
                        Please fill in all required fields.
                    </p>

                <% } else if ("weakpassword".equals(request.getParameter("status"))) { %>

                    <p class="error-message">
                        Password must be at least 8 characters long.
                    </p>

                <% } else if ("mismatch".equals(request.getParameter("status"))) { %>

                    <p class="error-message">
                        Passwords do not match!
                    </p>

                <% } else if ("exists".equals(request.getParameter("status"))) { %>

                    <p class="error-message">
                        This email is already registered.
                    </p>

                <% } else if ("success".equals(request.getParameter("status"))) { %>

                    <p class="success-message">
                        Registration successful!
                    </p>

                <% } else if ("failed".equals(request.getParameter("status"))) { %>

                    <p class="error-message">
                        Registration failed. Please try again.
                    </p>

                <% } %>

                <form class="form auth-form"
                      action="RegisterServlet"
                      method="POST">

                    <label for="student-name">Student Name</label>

                    <input
                        id="student-name"
                        name="studName"
                        type="text"
                        required>

                    <label for="student-email">Email</label>

                    <input
                        id="student-email"
                        name="studEmail"
                        type="email"
                        required>

                    <label for="student-password">Password</label>

                    <input
                        id="student-password"
                        name="studPassword"
                        type="password"
                        minlength="8"
                        autocomplete="new-password"
                        required>

                    <label for="confirm-password">Confirm Password</label>

                    <input
                        id="confirm-password"
                        name="confirmPassword"
                        type="password"
                        minlength="8"
                        autocomplete="new-password"
                        required>

                    <div class="auth-actions">

                        <button class="button" type="submit">
                            Register
                        </button>

                        <a class="button button-light"
                           href="login.jsp">
                            Cancel
                        </a>

                    </div>

                    <p class="account-link">
                        Already have an account?
                        <a href="login.jsp">Login here</a>
                    </p>

                </form>

            </section>

        </div>

    </main>

</body>
</html>