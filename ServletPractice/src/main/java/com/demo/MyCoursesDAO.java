package com.demo;

import java.sql.SQLException;
import java.util.List;

import org.hibernate.Session;

import com.demo.util.HibernateUtil;

public class MyCoursesDAO {

    public List<Course> getCoursesByStudentId(int studentId)
            throws SQLException {

        String hql = "SELECT r.course "
                   + "FROM Registration r "
                   + "WHERE r.student.id = :studentId "
                   + "ORDER BY r.registrationDate DESC";

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(hql, Course.class)
                    .setParameter("studentId", studentId)
                    .getResultList();
        }
    }
}