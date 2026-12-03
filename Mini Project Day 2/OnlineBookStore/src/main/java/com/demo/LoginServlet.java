package com.demo;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username.equals("admin") && password.equals("1234")) {

            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            response.setContentType("text/html");
            response.getWriter().println(
                "<h2>Login successful!</h2>" +
                "<p>Welcome, " + username + "</p>" +
                "<a href='catalogue.html'>View Books</a>"
            );

        } else {
            response.setContentType("text/html");
            response.getWriter().println(
                "<h2>Invalid username or password</h2>" +
                "<a href='login.html'>Try Again</a>"
            );
        }
    }
}