package com.demo;

import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.util.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/forgot-password")
public class ForgotPasswordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String newPassword = request.getParameter("newPassword");
        String confirmPassword = request.getParameter("confirmPassword");

        if (email != null) {
            email = email.trim();
        }

        if (email == null || email.isEmpty()
                || newPassword == null || newPassword.isEmpty()
                || confirmPassword == null || confirmPassword.isEmpty()) {

            showMessage(request, response, "Please fill in all fields.");
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            showMessage(request, response, "Please enter a valid email address.");
            return;
        }

        if (newPassword.length() < 6) {
            showMessage(request, response,
                    "Password must contain at least 6 characters.");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            showMessage(request, response, "Passwords do not match.");
            return;
        }

        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            int rowsUpdated = session.createMutationQuery(
                    "UPDATE Student s SET s.password = :password WHERE s.email = :email")
                    .setParameter("password", newPassword)
                    .setParameter("email", email)
                    .executeUpdate();

            transaction.commit();

            if (rowsUpdated > 0) {
                request.setAttribute(
                        "message",
                        "Password reset successful. Please log in."
                );
                request.getRequestDispatcher("/login.jsp")
                        .forward(request, response);
            } else {
                showMessage(request, response,
                        "No student account found with that email.");
            }

        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new ServletException("Unable to reset password.", e);
        }
    }

    private void showMessage(
            HttpServletRequest request,
            HttpServletResponse response,
            String message)
            throws ServletException, IOException {

        request.setAttribute("message", message);
        request.getRequestDispatcher("/forgot-password.jsp")
                .forward(request, response);
    }
}