<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List,com.demo.Course" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Courses</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="container">
        <h2>My Registered Courses</h2>

        <%
            List<Course> courses =
                (List<Course>) request.getAttribute("courses");

            if (courses != null && !courses.isEmpty()) {
        %>

        <table>
            <tr>
                <th>Course ID</th>
                <th>Course Name</th>
                <th>Instructor</th>
                <th>Duration</th>
            </tr>

            <% for (Course course : courses) { %>
            <tr>
                <td><%= course.getId() %></td>
                <td><%= course.getName() %></td>
                <td><%= course.getInstructor() %></td>
                <td><%= course.getDuration() %></td>
            </tr>
            <% } %>
        </table>

        <% } else { %>
            <p>You have not registered for any courses yet.</p>
        <% } %>

        <p>
            <a class="button"
               href="<%= request.getContextPath() %>/courses">
                Browse Available Courses
            </a>
        </p>
    </div>

</body>
</html>