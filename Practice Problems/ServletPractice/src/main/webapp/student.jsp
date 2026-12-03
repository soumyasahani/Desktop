<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Details</title>
</head>
<body>

    <h2>Student Information</h2>

    <%
        String name = "Rahul";
        int age = 20;
        String course = "Computer Engineering";
    %>

    <p>Name: <%= name %></p>
    <p>Age: <%= age %></p>
    <p>Course: <%= course %></p>

</body>
</html>