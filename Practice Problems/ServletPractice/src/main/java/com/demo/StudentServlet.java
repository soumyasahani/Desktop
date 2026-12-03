package com.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("name");
        String age = request.getParameter("age");

        PrintWriter out = response.getWriter();

        if (name == null || name.trim().isEmpty()
                || age == null || age.trim().isEmpty()) {

            out.println("<h2>Please enter all details.</h2>");

        } else {
            out.println("<h2>Student Details</h2>");
            out.println("<p>Name: " + name + "</p>");
            out.println("<p>Age: " + age + "</p>");
        }
    }
}