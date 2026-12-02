package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    private List<Student> students = new ArrayList<>();

    // Student class
    private static class Student {
        String name;
        String roll;

        Student(String name, String roll) {
            this.name = name;
            this.roll = roll;
        }
    }

    // Display page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Student Registration System</h2>");

        // Display message
        String message = request.getParameter("message");

        if ("registered".equals(message)) {
            out.println("<p>Student registered successfully.</p>");
        } else if ("duplicate".equals(message)) {
            out.println("<p>Roll number already exists.</p>");
        } else if ("updated".equals(message)) {
            out.println("<p>Student updated successfully.</p>");
        } else if ("notfound".equals(message)) {
            out.println("<p>Student not found.</p>");
        } else if ("deleted".equals(message)) {
            out.println("<p>Student deleted successfully.</p>");
        }

        // Register student
        out.println("<h3>Register Student</h3>");
        out.println("<form method='post'>");
        out.println("<input type='hidden' name='action' value='register'>");
        out.println("Student Name: <input type='text' name='name' required><br><br>");
        out.println("Roll Number: <input type='text' name='roll' required><br><br>");
        out.println("<input type='submit' value='Register Student'>");
        out.println("</form>");

        // Search student
        out.println("<h3>Search Student</h3>");
        out.println("<form method='get'>");
        out.println("Roll Number: <input type='text' name='searchRoll' required>");
        out.println("<input type='submit' value='Search'>");
        out.println("</form>");

        // Display search result
        String searchRoll = request.getParameter("searchRoll");

        if (searchRoll != null && !searchRoll.trim().isEmpty()) {
            Student foundStudent = findStudent(searchRoll.trim());

            if (foundStudent != null) {
                out.println("<p>Found: Name: "
                        + escapeHtml(foundStudent.name)
                        + ", Roll Number: "
                        + escapeHtml(foundStudent.roll)
                        + "</p>");
            } else {
                out.println("<p>Student not found.</p>");
            }
        }

        // Update student
        out.println("<h3>Update Student Name</h3>");
        out.println("<form method='post'>");
        out.println("<input type='hidden' name='action' value='update'>");
        out.println("Roll Number: <input type='text' name='roll' required><br><br>");
        out.println("New Name: <input type='text' name='name' required><br><br>");
        out.println("<input type='submit' value='Update Student'>");
        out.println("</form>");

        // Delete student
        out.println("<h3>Delete Student</h3>");
        out.println("<form method='post'>");
        out.println("<input type='hidden' name='action' value='delete'>");
        out.println("Roll Number: <input type='text' name='roll' required>");
        out.println("<input type='submit' value='Delete Student'>");
        out.println("</form>");

        // Display all students
        out.println("<h3>Registered Students</h3>");

        if (students.isEmpty()) {
            out.println("<p>No students registered yet.</p>");
        } else {
            for (Student student : students) {
                out.println("<p>Name: " + escapeHtml(student.name)
                        + ", Roll Number: " + escapeHtml(student.roll)
                        + "</p>");
            }
        }

        out.println("</body></html>");
    }

    // Process form submissions
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String name = request.getParameter("name");
        String roll = request.getParameter("roll");

        if (name != null) {
            name = name.trim();
        }

        if (roll != null) {
            roll = roll.trim();
        }

        // Register student
        if ("register".equals(action)) {

            if (name == null || name.isEmpty()
                    || roll == null || roll.isEmpty()) {
                response.sendRedirect("student");
                return;
            }

            if (findStudent(roll) != null) {
                response.sendRedirect("student?message=duplicate");
                return;
            }

            students.add(new Student(name, roll));
            response.sendRedirect("student?message=registered");
        }

        // Update student
        else if ("update".equals(action)) {

            if (name == null || name.isEmpty()
                    || roll == null || roll.isEmpty()) {
                response.sendRedirect("student");
                return;
            }

            Student student = findStudent(roll);

            if (student != null) {
                student.name = name;
                response.sendRedirect("student?message=updated");
            } else {
                response.sendRedirect("student?message=notfound");
            }
        }

        // Delete student
        else if ("delete".equals(action)) {

            if (roll == null || roll.isEmpty()) {
                response.sendRedirect("student");
                return;
            }

            Student student = findStudent(roll);

            if (student != null) {
                students.remove(student);
                response.sendRedirect("student?message=deleted");
            } else {
                response.sendRedirect("student?message=notfound");
            }
        }

        // Unknown action
        else {
            response.sendRedirect("student");
        }
    }

    // Find student using roll number
    private Student findStudent(String roll) {

        for (Student student : students) {
            if (student.roll.equals(roll)) {
                return student;
            }
        }

        return null;
    }

    // Prevent entered text from being treated as HTML
    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
}