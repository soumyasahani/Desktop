<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Students</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="container">
        <h2>All Students and Course Registrations</h2>

        <%
            List<String[]> students =
                (List<String[]>) request.getAttribute("students");

            if (students == null || students.isEmpty()) {
        %>
            <p>No students found.</p>
        <%
            } else {
        %>
            <table>
                <tr>
                    <th>Student ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Registered Course</th>
                </tr>

                <% for (String[] student : students) { %>
                    <tr>
                        <td><%= student[0] %></td>
                        <td><%= student[1] %></td>
                        <td><%= student[2] %></td>
                        <td>
                            <%= student[3] == null
                                ? "Not registered"
                                : student[3] %>
                        </td>
                    </tr>
                <% } %>
            </table>
        <%
            }
        %>

        <p>
            <a class="button" href="admin-logout">Admin Logout</a>
            <a class="button" href="admin-dashboard.jsp">Back to Admin Dashboard</a>
        </p>
    </div>

</body>
</html>