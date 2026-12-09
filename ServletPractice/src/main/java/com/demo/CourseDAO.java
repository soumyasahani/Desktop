package com.demo;

import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.SQLException;
import java.util.List;

public class CourseDAO {

    // DISPLAY ALL COURSES
    public List<Course> getAllCourses() throws SQLException {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "from Course", Course.class
            ).getResultList();
        }
    }

    // ADD COURSE
    public boolean addCourse(Course course) throws SQLException {

        validateSeatCount(
                course.getTotalSeats(),
                course.getAvailableSeats());

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(course);
            transaction.commit();

            return true;

        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }

    // UPDATE COURSE
    public boolean updateCourse(Course course) throws SQLException {

        validateSeatCount(
                course.getTotalSeats(),
                course.getAvailableSeats());

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Course existingCourse =
                    session.get(Course.class, course.getId());

            if (existingCourse == null) {
                transaction.commit();
                return false;
            }

            existingCourse.setName(course.getName());
            existingCourse.setInstructor(course.getInstructor());
            existingCourse.setDuration(course.getDuration());
            existingCourse.setTotalSeats(course.getTotalSeats());
            existingCourse.setAvailableSeats(course.getAvailableSeats());

            transaction.commit();
            return true;

        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }

    // DELETE COURSE
    public boolean deleteCourse(int id) throws SQLException {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Course course = session.get(Course.class, id);

            if (course == null) {
                transaction.commit();
                return false;
            }

            session.remove(course);
            transaction.commit();

            return true;

        } catch (RuntimeException e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }

    // VALIDATE SEAT COUNTS
    private void validateSeatCount(int totalSeats, int availableSeats) {
        if (totalSeats < 0
                || availableSeats < 0
                || availableSeats > totalSeats) {
            throw new IllegalArgumentException(
                    "Seat counts must be non-negative, and available seats "
                    + "cannot exceed total seats.");
        }
    }
}