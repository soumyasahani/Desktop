package com.practice;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ArchitecturePractice {

    public static void main(String[] args) {

       
        Configuration configuration =
                new Configuration().configure("hibernate.cfg.xml");

 
        SessionFactory factory =
                configuration.buildSessionFactory();

        try (Session session = factory.openSession()) {

            
            Transaction transaction = session.beginTransaction();
            transaction.commit();

            System.out.println("Configuration loaded successfully.");
            System.out.println("SessionFactory created.");
            System.out.println("Session opened and closed.");
            System.out.println("Transaction committed.");
        } finally {
            factory.close();
        }
    }
}