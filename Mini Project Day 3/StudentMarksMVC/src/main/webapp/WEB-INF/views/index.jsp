<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Marks Management</title>
</head>
<body>
    <h1>Student Marks Management System</h1>

<h1>Student Marks</h1>

<form action="${pageContext.request.contextPath}/students" method="post">
    <input type="hidden" name="action" value="add">

    Student Name:
    <input type="text" name="name" required>

    Roll Number:
    <input type="text" name="rollNumber" required>

    Marks:
    <input type="number" name="marks" min="0" max="100" required>

    <button type="submit">Add Student</button>
</form>

    <h2>Registered Students</h2>
    <table border="1" cellpadding="8">
        <tr>
            <th>Name</th>
            <th>Roll Number</th>
            <th>Marks</th>
            <th>Percentage</th>
            <th>Grade</th>
            <th>Update Marks</th>
            <th>Delete</th>
        </tr>

        <c:forEach var="student" items="${students}">
            <tr>
                <td><c:out value="${student.name}"/></td>
                <td><c:out value="${student.rollNumber}"/></td>
                <td><c:out value="${student.marks}"/></td>
                <td><c:out value="${student.percentage}"/>%</td>
                <td><c:out value="${student.grade}"/></td>

                <td>
                    <form action="${pageContext.request.contextPath}/students"
                          method="post">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="id" value="${student.id}">
                        <input type="number" name="marks"
                               min="0" max="100" required>
                        <button type="submit">Update</button>
                    </form>
                </td>

                <td>
                    <form action="${pageContext.request.contextPath}/students"
                          method="post">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${student.id}">
                        <button type="submit">Delete</button>
                    </form>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty students}">
            <tr>
                <td colspan="7">No students added yet.</td>
            </tr>
        </c:if>
    </table>
</body>
</html>