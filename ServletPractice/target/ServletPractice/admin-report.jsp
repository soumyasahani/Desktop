<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="java.util.Map" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Course-wise Registration Report</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="container">
        <h2>Course-wise Registration Report</h2>

        <%
            Map<String, Long> report =
                (Map<String, Long>) request.getAttribute("report");

            if (report == null || report.isEmpty()) {
        %>
            <p>No course registrations found.</p>
        <%
            } else {
        %>
            <table>
                <tr>
                    <th>Course</th>
                    <th>Total Registrations</th>
                </tr>

                <% for (Map.Entry<String, Long> entry : report.entrySet()) { %>
                    <tr>
                        <td><%= entry.getKey() %></td>
                        <td><%= entry.getValue() %></td>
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