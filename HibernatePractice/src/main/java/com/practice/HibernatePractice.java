package com.practice;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernatePractice {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration()
                        .configure("hibernate.cfg.xml")
                        .buildSessionFactory();

        try (Session session = factory.openSession()) {

            Transaction transaction = session.beginTransaction();

            try {
                Student student =
                        new Student("Alice", "alice.practice@example.com");

               
                session.persist(student);

                transaction.commit();

                System.out.println("Student saved successfully!");
                System.out.println("Generated ID: " + student.getId());

                
                Student savedStudent =
                        session.get(Student.class, student.getId());

                System.out.println("Retrieved student:");
                System.out.println("ID: " + savedStudent.getId());
                System.out.println("Name: " + savedStudent.getName());
                System.out.println("Email: " + savedStudent.getEmail());

            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }

        } finally {
            factory.close();
        }
    }
}