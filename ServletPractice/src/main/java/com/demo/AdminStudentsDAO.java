package com.demo;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;

import com.demo.util.HibernateUtil;

public class AdminStudentsDAO {

    public List<String[]> getAllStudents() throws SQLException {
        List<String[]> students = new ArrayList<>();

        String sql = "SELECT s.id, s.name, s.email, c.name AS course_name "
                   + "FROM students s "
                   + "LEFT JOIN registrations r ON s.id = r.student_id "
                   + "LEFT JOIN courses c ON r.course_id = c.id "
                   + "ORDER BY s.id";

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Object[]> results =
                    session.createNativeQuery(sql, Object[].class).getResultList();

            for (Object[] row : results) {
                String[] student = {
                    String.valueOf(((Number) row[0]).intValue()),
                    (String) row[1],
                    (String) row[2],
                    (String) row[3]
                };

                students.add(student);
            }
        }

        return students;
    }
}