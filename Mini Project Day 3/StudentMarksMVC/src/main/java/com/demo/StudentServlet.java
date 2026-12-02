package com.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private static final Map<Integer, Student> students =
            new LinkedHashMap<>();

    private static int nextId = 1;

    // Display the student marks page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "students",
                new ArrayList<>(students.values())
        );

        request.getRequestDispatcher("/WEB-INF/views/index.jsp")
               .forward(request, response);
    }

    // Handle Add, Update, and Delete requests
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {

                String name = request.getParameter("name").trim();
                String rollNumber =
                        request.getParameter("rollNumber").trim();

                int marks = Integer.parseInt(
                        request.getParameter("marks")
                );

                if (!name.isEmpty()
                        && !rollNumber.isEmpty()
                        && marks >= 0
                        && marks <= 100) {

                    Student student = new Student(
                            nextId++, name, rollNumber, marks
                    );

                    students.put(student.getId(), student);
                }

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(
                        request.getParameter("id")
                );

                int marks = Integer.parseInt(
                        request.getParameter("marks")
                );

                Student student = students.get(id);

                if (student != null && marks >= 0 && marks <= 100) {
                    student.setMarks(marks);
                }

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(
                        request.getParameter("id")
                );

                students.remove(id);
            }

        } catch (NumberFormatException | NullPointerException e) {
            // Ignore invalid or missing form values.
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }
}