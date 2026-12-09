package com.practice;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TransactionPractice {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            try {
                Product product = session.get(Product.class, 1);

                if (product != null) {
                    product.setPrice(100.00);
                    System.out.println("Price updated to: " + product.getPrice());
                } else {
                    System.out.println("Product with ID 1 not found.");
                }

                tx.commit();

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