<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Login</title>
    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

    <div class="container">
        <h2>Admin Login</h2>

        <% if ("1".equals(request.getParameter("error"))) { %>
            <p class="error">Invalid username or password.</p>
        <% } %>

        <form action="<%= request.getContextPath() %>/admin-login"
              method="post">

            <label for="username">Admin Username:</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required>

            <button type="submit">Admin Login</button>
        </form>

    

        <p>
            <a href="<%= request.getContextPath() %>/index.html">
                Back to Home
            </a>
        </p>
    </div>

</body>
</html>