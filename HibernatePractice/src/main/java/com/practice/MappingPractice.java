package com.practice;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MappingPractice {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            try {
                Product product = new Product();
                session.persist(product);
                tx.commit();

                System.out.println("Product saved with ID: " + product.getId());

                Product found = session.get(Product.class, product.getId());
                System.out.println("Retrieved: " + found.getName());
                System.out.println("Price: " + found.getPrice());

            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        } finally {
            factory.close();
        }
    }
}