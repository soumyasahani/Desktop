<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Login</title>
    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

    <div class="container">
        <h2>Student Login</h2>

        <%
            String message = (String) request.getAttribute("message");
            if (message != null) {
        %>
            <p class="error"><%= message %></p>
        <%
            }
        %>

        <form action="<%= request.getContextPath() %>/student" method="post">
            <input type="hidden" name="action" value="login">

            <label for="email">Email:</label>
            <input type="email" id="email" name="email" required>

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>

            <p class="forgot-password">
                <a href="<%= request.getContextPath() %>/forgot-password.jsp">
                    Forgot Password?
                </a>
            </p>

            <button type="submit">Login</button>
        </form>

        <p>New student?
            <a href="<%= request.getContextPath() %>/register.jsp">Register here</a>
        </p>

        <p>
            <a href="<%= request.getContextPath() %>/index.html">Back to Home</a>
        </p>
    </div>

</body>
</html>