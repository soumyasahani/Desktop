package com.demo;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin-students")
public class AdminStudentsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            AdminStudentsDAO dao = new AdminStudentsDAO();
            List<String[]> students = dao.getAllStudents();

            request.setAttribute("students", students);
            request.getRequestDispatcher("/admin-students.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to load student records.", e);
        }
    }
}