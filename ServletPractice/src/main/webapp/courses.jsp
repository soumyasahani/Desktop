<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.demo.Course" %>

<%
    List<Course> courses =
        (List<Course>) request.getAttribute("courses");

    boolean studentLoggedIn = session.getAttribute("studentId") != null;
    boolean adminLoggedIn =
        Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"));

    String selectedDuration =
        (String) request.getAttribute("selectedDuration");
    String selectedMinSeats =
        (String) request.getAttribute("selectedMinSeats");
    String selectedSort =
        (String) request.getAttribute("selectedSort");

    String registrationMessage =
        (String) session.getAttribute("registrationMessage");

    if (registrationMessage != null) {
        session.removeAttribute("registrationMessage");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Available Courses</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="container">

    <h2>Available Courses</h2>

    <% if (registrationMessage != null) { %>
        <p class="success"><strong><%= registrationMessage %></strong></p>
    <% } %>

    <h3>Filter and Sort Courses</h3>

    <form action="<%= request.getContextPath() %>/courses" method="get">
        <label>Duration:</label>
        <input type="text" name="duration"
               placeholder="e.g. 3 Months"
               value="<%= selectedDuration == null ? "" : selectedDuration %>">

        <label>Minimum Available Seats:</label>
        <input type="number" name="minSeats" min="0"
               value="<%= selectedMinSeats == null ? "" : selectedMinSeats %>">

        <label>Sort By:</label>
        <select name="sortBy">
            <option value="" <%= "".equals(selectedSort) ? "selected" : "" %>>
                No sorting
            </option>
            <option value="name" <%= "name".equals(selectedSort) ? "selected" : "" %>>
                Course Name
            </option>
            <option value="duration" <%= "duration".equals(selectedSort) ? "selected" : "" %>>
                Duration
            </option>
            <option value="seats" <%= "seats".equals(selectedSort) ? "selected" : "" %>>
                Available Seats
            </option>
        </select>

        <button type="submit">Apply</button>
        <a href="<%= request.getContextPath() %>/courses">Clear</a>
    </form>

    <% if (courses == null || courses.isEmpty()) { %>
        <p>No courses found.</p>
    <% } else { %>

        <table>
            <tr>
                <th>ID</th>
                <th>Course Name</th>
                <th>Instructor</th>
                <th>Duration</th>
                <th>Total Seats</th>
                <th>Available Seats</th>

                <% if (studentLoggedIn || !adminLoggedIn) { %>
                    <th>Register</th>
                <% } %>

                <% if (adminLoggedIn) { %>
                    <th>Admin Actions</th>
                <% } %>
            </tr>

            <% for (Course course : courses) { %>
                <tr>
                    <td><%= course.getId() %></td>
                    <td><%= course.getName() %></td>
                    <td><%= course.getInstructor() %></td>
                    <td><%= course.getDuration() %></td>
                    <td><%= course.getTotalSeats() %></td>
                    <td><%= course.getAvailableSeats() %></td>

                    <% if (studentLoggedIn || !adminLoggedIn) { %>
                        <td>
                            <% if (!studentLoggedIn && !adminLoggedIn) { %>
                                <a href="<%= request.getContextPath() %>/login.jsp">
                                    Login to register
                                </a>
                            <% } else if (studentLoggedIn && course.getAvailableSeats() > 0) { %>
                                <form action="<%= request.getContextPath() %>/register-course"
                                      method="post">
                                    <input type="hidden" name="courseId"
                                           value="<%= course.getId() %>">
                                    <button type="submit">Register</button>
                                </form>
                            <% } else if (studentLoggedIn) { %>
                                <span>Full</span>
                            <% } %>
                        </td>
                    <% } %>

                    <% if (adminLoggedIn) { %>
                        <td>
                            <form action="<%= request.getContextPath() %>/courses"
                                  method="post">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="id"
                                       value="<%= course.getId() %>">

                                <label>Name:</label>
                                <input type="text" name="name"
                                       value="<%= course.getName() %>" required>

                                <label>Instructor:</label>
                                <input type="text" name="instructor"
                                       value="<%= course.getInstructor() %>" required>

                                <label>Duration:</label>
                                <input type="text" name="duration"
                                       value="<%= course.getDuration() %>" required>

                                <label>Total Seats:</label>
                                <input type="number" name="totalSeats" min="0"
                                       value="<%= course.getTotalSeats() %>" required>

                                <label>Available Seats:</label>
                                <input type="number" name="availableSeats" min="0"
                                       value="<%= course.getAvailableSeats() %>" required>

                                <button type="submit">Update</button>
                            </form>

                            <form action="<%= request.getContextPath() %>/courses"
                                  method="post"
                                  onsubmit="return confirm('Delete this course?');">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id"
                                       value="<%= course.getId() %>">
                                <button type="submit">Delete</button>
                            </form>
                        </td>
                    <% } %>
                </tr>
            <% } %>
        </table>

    <% } %>

    <% if (adminLoggedIn) { %>
        <h3>Add a Course</h3>

        <form action="<%= request.getContextPath() %>/courses" method="post">
            <input type="hidden" name="action" value="add">

            <label>Course Name:</label>
            <input type="text" name="name" required>

            <label>Instructor:</label>
            <input type="text" name="instructor" required>

            <label>Duration:</label>
            <input type="text" name="duration" required>

            <label>Total Seats:</label>
            <input type="number" name="totalSeats" min="0" required>

            <label>Available Seats:</label>
            <input type="number" name="availableSeats" min="0" required>

            <button type="submit">Add Course</button>
        </form>
    <% } %>

    <hr>

    <% if (adminLoggedIn) { %>
        <p>
            <a href="<%= request.getContextPath() %>/admin-dashboard.jsp">
                Back to Admin Dashboard
            </a>
        </p>
        <p>
            <a href="<%= request.getContextPath() %>/admin-logout">
                Admin Logout
            </a>
        </p>
    <% } else if (studentLoggedIn) { %>
        <p>
            <a href="<%= request.getContextPath() %>/dashboard.jsp">
                Back to Student Dashboard
            </a>
        </p>
    <% } else { %>
        <p>
            <a href="<%= request.getContextPath() %>/index.html">
                Back to Home
            </a>
        </p>
    <% } %>

</div>

</body>
</html>