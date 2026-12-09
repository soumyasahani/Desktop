package com.demo;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;

import com.demo.util.HibernateUtil;

public class AdminReportDAO {

    public Map<String, Long> getCourseWiseReport() throws SQLException {

        Map<String, Long> report = new LinkedHashMap<>();

        String sql = "SELECT c.name, COUNT(*) "
                   + "FROM registrations r "
                   + "JOIN courses c ON r.course_id = c.id "
                   + "GROUP BY c.name "
                   + "ORDER BY c.name";

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            List<Object[]> results =
                    session.createNativeQuery(sql, Object[].class).getResultList();

            for (Object[] row : results) {
                String courseName = (String) row[0];
                Long count = ((Number) row[1]).longValue();

                report.put(courseName, count);
            }
        }

        return report;
    }
}