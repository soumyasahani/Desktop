package com.demo;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-courses")
public class MyCoursesServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MyCoursesDAO myCoursesDAO;

    @Override
    public void init() {
        myCoursesDAO = new MyCoursesDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("studentId") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int studentId = (Integer) session.getAttribute("studentId");

        try {
            List<Course> courses =
                    myCoursesDAO.getCoursesByStudentId(studentId);

            request.setAttribute("courses", courses);
            request.getRequestDispatcher("/my-courses.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                    "Unable to load your registered courses.", e);
        }
    }
}