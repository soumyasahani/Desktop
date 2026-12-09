package com.demo;

import com.demo.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List;

public class HibernateTest {

    public static void main(String[] args) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            List<Course> courses =
                    session.createQuery("from Course", Course.class)
                            .getResultList();

            System.out.println("Courses found: " + courses.size());

            for (Course course : courses) {
                System.out.println(
                        course.getId() + " | " +
                        course.getName() + " | " +
                        course.getInstructor() + " | " +
                        course.getAvailableSeats()
                );
            }

        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}