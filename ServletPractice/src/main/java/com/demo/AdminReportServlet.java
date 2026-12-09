package com.demo;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin-report")
public class AdminReportServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AdminReportDAO reportDAO;

    @Override
    public void init() {
        reportDAO = new AdminReportDAO();
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {
            Map<String, Long> report = reportDAO.getCourseWiseReport();

            request.setAttribute("report", report);
            request.getRequestDispatcher("/admin-report.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException("Unable to generate course report.", e);
        }
    }
}