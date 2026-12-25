
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Login - E-HostelCare</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body class="auth-page">

  <header class="auth-header">
    <a class="auth-brand" href="login.jsp">
      <img src="img/logo.jpg.jpeg" alt="E-HostelCare" width="48" height="48">
      <span class="auth-brand-text">
        <span class="auth-brand-name">E-HostelCare</span>
        <span class="auth-brand-tagline">Hostel Maintenance &amp; Repair System</span>
      </span>
    </a>

    <nav class="auth-nav" aria-label="Main navigation">
      <a class="active" href="login.jsp" aria-current="page">Login</a>
      <a href="register.jsp">Register</a>
    </nav>
  </header>

  <main class="auth-layout">
    <div class="auth-content">

      <section class="auth-welcome" aria-labelledby="welcome-title">
        <h1 id="welcome-title">Spotted an issue?</h1>
        <p>Log in to report and track your facility complaints
          <span class="highlight">easily</span>.
        </p>
      </section>

      <section class="auth-card" aria-labelledby="login-title">
        <p class="auth-label">USER LOGIN</p>
        <h2 id="login-title">Login</h2>

        <% if ("invalid".equals(request.getParameter("status"))) { %>
          <p class="error-message">Invalid email or password.</p>
        <% } else if ("empty".equals(request.getParameter("status"))) { %>
          <p class="error-message">Please fill in all required fields.</p>
        <% } %>

        <form class="form auth-form"
              action="LoginServlet" method="POST">

          <fieldset class="role-options" aria-label="Select your role">
            <div class="role-options-list">
              <label>
                <input type="radio" name="role" value="student" checked>
                Student
              </label>

              <label>
                <input type="radio" name="role" value="technician">
                Technician
              </label>

              <label>
                <input type="radio" name="role" value="admin">
                Admin
              </label>
            </div>
          </fieldset>

          <label for="login-email">Email</label>
          <input id="login-email" name="email" type="email"
                 autocomplete="username" required>

          <label for="login-password">Password</label>
          <input id="login-password" name="password" type="password"
                 autocomplete="current-password" required>

          <button class="button" type="submit">Login</button>

          <p class="account-link" id="register-link">
            Don't have a student account?
            <a href="register.jsp">Register here</a>
          </p>

        </form>
      </section>
    </div>
  </main>

  <script>
    var registerLink = document.getElementById('register-link');
    var roleRadios = document.querySelectorAll('input[name="role"]');

    for (var i = 0; i < roleRadios.length; i++) {
      roleRadios[i].addEventListener('change', function () {
        registerLink.hidden = (this.value !== 'student');
      });
    }
  </script>

</body>
</html>
