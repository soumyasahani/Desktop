package com.demo;

import java.io.IOException;
import java.sql.SQLException;

import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if ("register".equals(action)) {
            registerStudent(request, response);
        } else if ("login".equals(action)) {
            loginStudent(request, response);
        } else {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid action."
            );
        }
    }

    private void registerStudent(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = trim(request.getParameter("name"));
        String email = trim(request.getParameter("email"));
        String password = request.getParameter("password");
        String mobile = trim(request.getParameter("mobile"));

        String error = null;

        if (isEmpty(name) || isEmpty(email)
                || isEmpty(password) || isEmpty(mobile)) {
            error = "Please fill in all fields.";
        } else if (name.length() < 2) {
            error = "Name must contain at least 2 characters.";
        } else if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            error = "Please enter a valid email address.";
        } else if (password.length() < 6) {
            error = "Password must contain at least 6 characters.";
        } else if (!mobile.matches("[0-9]{10}")) {
            error = "Mobile number must contain exactly 10 digits.";
        }

        if (error != null) {
            request.setAttribute("message", error);
            request.getRequestDispatcher("/register.jsp")
                    .forward(request, response);
            return;
        }

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            Transaction transaction = null;

            try {
                transaction = session.beginTransaction();

                Student student = new Student();
                student.setName(name);
                student.setEmail(email);
                student.setPassword(password);
                student.setMobile(mobile);

                session.persist(student);
                transaction.commit();

            } catch (RuntimeException e) {

                // Roll back before the Session is closed.
                if (transaction != null && transaction.isActive()) {
                    try {
                        transaction.rollback();
                    } catch (RuntimeException rollbackError) {
                        e.addSuppressed(rollbackError);
                    }
                }

                if (hasDuplicateKeyError(e)) {
                    request.setAttribute(
                            "message",
                            "This email is already registered."
                    );

                    request.getRequestDispatcher("/register.jsp")
                            .forward(request, response);
                    return;
                }

                throw new ServletException(
                        "Unable to register student.", e
                );
            }
        }

        request.setAttribute(
                "message",
                "Registration successful. Please log in."
        );

        request.getRequestDispatcher("/login.jsp")
                .forward(request, response);
    }

    private void loginStudent(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = trim(request.getParameter("email"));
        String password = request.getParameter("password");

        if (isEmpty(email) || isEmpty(password)) {
            request.setAttribute(
                    "message",
                    "Please enter your email and password."
            );

            request.getRequestDispatcher("/login.jsp")
                    .forward(request, response);
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            request.setAttribute(
                    "message",
                    "Please enter a valid email address."
            );

            request.getRequestDispatcher("/login.jsp")
                    .forward(request, response);
            return;
        }

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            Student student = session.createQuery(
                    "from Student where email = :email and password = :password",
                    Student.class
            )
            .setParameter("email", email)
            .setParameter("password", password)
            .uniqueResult();

            if (student != null) {
                HttpSession httpSession = request.getSession();

                httpSession.setAttribute("studentId", student.getId());
                httpSession.setAttribute("studentName", student.getName());
                httpSession.setAttribute("studentEmail", student.getEmail());

                response.sendRedirect(
                        request.getContextPath() + "/dashboard.jsp"
                );

            } else {
                request.setAttribute(
                        "message",
                        "Invalid email or password."
                );

                request.getRequestDispatcher("/login.jsp")
                        .forward(request, response);
            }

        } catch (RuntimeException e) {
            throw new ServletException("Unable to log in.", e);
        }
    }

    private boolean hasDuplicateKeyError(Throwable error) {
        Throwable current = error;

        while (current != null) {
            if (current instanceof SQLException) {
                SQLException sqlException = (SQLException) current;

                if ("23000".equals(sqlException.getSQLState())) {
                    return true;
                }
            }

            current = current.getCause();
        }

        return false;
    }

    private String trim(String value) {
        return value == null ? null : value.trim();
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}