<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    if (session.getAttribute("studentId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String studentName = (String) session.getAttribute("studentName");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="container">
        <h2>Welcome, <%= studentName %>!</h2>

        <h3>Student Menu</h3>

        <p>
            <a href="courses" class="button">View Available Courses</a>
        </p>

        <p>
            <a href="my-courses" class="button">View My Courses</a>
        </p>

        <hr>

        <p>
            <a href="logout" class="button">Logout</a>
        </p>
    </div>

</body>
</html>