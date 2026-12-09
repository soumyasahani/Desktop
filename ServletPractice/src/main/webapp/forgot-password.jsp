<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Forgot Password</title>
    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

    <div class="container">
        <h2>Reset Password</h2>

        <%
            String message = (String) request.getAttribute("message");
            if (message != null) {
        %>
            <p class="error"><%= message %></p>
        <%
            }
        %>

        <form action="<%= request.getContextPath() %>/forgot-password"
              method="post">

            <label for="email">Registered Email:</label>
            <input type="email" id="email" name="email" required>

            <label for="newPassword">New Password:</label>
            <input type="password" id="newPassword"
                   name="newPassword" minlength="6" required>

            <label for="confirmPassword">Confirm New Password:</label>
            <input type="password" id="confirmPassword"
                   name="confirmPassword" minlength="6" required>

            <button type="submit">Reset Password</button>
        </form>

        <p>
            <a href="<%= request.getContextPath() %>/login.jsp">
                Back to Login
            </a>
        </p>
    </div>

</body>
</html>