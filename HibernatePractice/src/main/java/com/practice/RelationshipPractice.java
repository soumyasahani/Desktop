package com.practice;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class RelationshipPractice {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        try (Session session = factory.openSession()) {
            Transaction tx = session.beginTransaction();

            try {
                Category category = new Category("Stationery");
                session.persist(category);

                Product product = new Product("Notebook", 75.50, category);
                session.persist(product);

                tx.commit();

                Product found = session.get(Product.class, product.getId());

                System.out.println("Product: " + found.getName());
                System.out.println("Category: " + found.getCategory().getName());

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