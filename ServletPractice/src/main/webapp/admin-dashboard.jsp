<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("adminLoggedIn") == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="container">
        <h2>Admin Dashboard</h2>
        <p>Welcome, Admin!</p>

        <h3>Admin Options</h3>

        <ul>
            <li><a href="courses">Manage Courses</a></li>
            <li><a href="admin-students">View All Students</a></li>
            <li><a href="admin-report">Course-wise Registration Report</a></li>
        </ul>

        <p><a href="admin-logout" class="button">Logout</a></p>
    </div>

</body>
</html>