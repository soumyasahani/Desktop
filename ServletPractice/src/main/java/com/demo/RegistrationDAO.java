package com.demo;

import com.demo.util.HibernateUtil;
import jakarta.persistence.LockModeType;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;

public class RegistrationDAO {

    public String registerCourse(int studentId, int courseId) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            // Confirm that the student exists.
            Student student = session.get(Student.class, studentId);

            if (student == null) {
                transaction.rollback();
                return "Student not found.";
            }

            // Lock this course row so concurrent requests cannot overbook it.
            Course course = session.find(
                    Course.class,
                    courseId,
                    LockModeType.PESSIMISTIC_WRITE
            );

            if (course == null) {
                transaction.rollback();
                return "Course not found.";
            }

            if (course.getAvailableSeats() <= 0) {
                transaction.rollback();
                return "Sorry, this course is full.";
            }

            // Create the registration.
            Registration registration = new Registration();
            registration.setStudent(student);
            registration.setCourse(course);

            session.persist(registration);

            // Reduce available seats within the same transaction.
            course.setAvailableSeats(course.getAvailableSeats() - 1);

            transaction.commit();
            return "Course registration successful.";

        } catch (RuntimeException e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            // Detect MySQL's duplicate-key SQLState, including wrapped causes.
            if (hasDuplicateKeyError(e)) {
                return "You are already registered for this course.";
            }

            e.printStackTrace();
            return "Registration failed. Please try again.";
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
}