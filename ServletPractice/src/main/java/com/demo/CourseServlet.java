package com.demo;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/courses")
public class CourseServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CourseDAO courseDAO;

    @Override
    public void init() {
        courseDAO = new CourseDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        try {
            List<Course> courses = courseDAO.getAllCourses();

            String duration = request.getParameter("duration");
            String minSeatsText = request.getParameter("minSeats");
            String sortBy = request.getParameter("sortBy");

            // Filter by duration using Streams
            if (duration != null && !duration.trim().isEmpty()) {
                courses = courses.stream()
                        .filter(course -> duration.trim().equalsIgnoreCase(
                                course.getDuration()))
                        .collect(Collectors.toList());
            }

            // Filter by minimum available seats using Streams
            if (minSeatsText != null && !minSeatsText.trim().isEmpty()) {
                int minSeats = Integer.parseInt(minSeatsText);

                if (minSeats < 0) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "Minimum available seats cannot be negative.");
                    return;
                }

                courses = courses.stream()
                        .filter(course ->
                                course.getAvailableSeats() >= minSeats)
                        .collect(Collectors.toList());
            }

            // Sort using Comparator
            if ("name".equals(sortBy)) {
                courses.sort(Comparator.comparing(
                        Course::getName,
                        String.CASE_INSENSITIVE_ORDER));

            } else if ("duration".equals(sortBy)) {
                courses.sort(Comparator.comparing(
                        Course::getDuration,
                        String.CASE_INSENSITIVE_ORDER));

            } else if ("seats".equals(sortBy)) {
                courses.sort(Comparator.comparingInt(
                        Course::getAvailableSeats));
            }

            request.setAttribute("courses", courses);
            request.setAttribute("selectedDuration", duration);
            request.setAttribute("selectedMinSeats", minSeatsText);
            request.setAttribute("selectedSort", sortBy);

            request.getRequestDispatcher("/courses.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Minimum available seats must be a valid number.");

        } catch (Exception e) {
            throw new ServletException("Unable to load courses.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Only an authenticated admin can manage courses
        HttpSession session = request.getSession(false);

        if (session == null ||
                !Boolean.TRUE.equals(session.getAttribute("adminLoggedIn"))) {
            response.sendRedirect(
                    request.getContextPath() + "/admin-login.jsp");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {

                Course course = new Course();

                course.setName(request.getParameter("name"));
                course.setInstructor(request.getParameter("instructor"));
                course.setDuration(request.getParameter("duration"));

                int totalSeats =
                        Integer.parseInt(request.getParameter("totalSeats"));
                int availableSeats =
                        Integer.parseInt(request.getParameter("availableSeats"));

                if (!isValidSeatCount(totalSeats, availableSeats)) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "Seat counts must be non-negative, and available seats cannot exceed total seats.");
                    return;
                }

                course.setTotalSeats(totalSeats);
                course.setAvailableSeats(availableSeats);

                courseDAO.addCourse(course);

            } else if ("update".equals(action)) {

                Course course = new Course();

                course.setId(Integer.parseInt(request.getParameter("id")));
                course.setName(request.getParameter("name"));
                course.setInstructor(request.getParameter("instructor"));
                course.setDuration(request.getParameter("duration"));

                int totalSeats =
                        Integer.parseInt(request.getParameter("totalSeats"));
                int availableSeats =
                        Integer.parseInt(request.getParameter("availableSeats"));

                if (!isValidSeatCount(totalSeats, availableSeats)) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST,
                            "Seat counts must be non-negative, and available seats cannot exceed total seats.");
                    return;
                }

                course.setTotalSeats(totalSeats);
                course.setAvailableSeats(availableSeats);

                courseDAO.updateCourse(course);

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));
                courseDAO.deleteCourse(id);

            } else {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid action.");
                return;
            }

            response.sendRedirect(request.getContextPath() + "/courses");

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Course ID and seat counts must be valid numbers.");

        } catch (IllegalArgumentException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    e.getMessage());

        } catch (Exception e) {
            throw new ServletException("Unable to process course request.", e);
        }
    }

    private boolean isValidSeatCount(int totalSeats, int availableSeats) {
        return totalSeats >= 0
                && availableSeats >= 0
                && availableSeats <= totalSeats;
    }
}