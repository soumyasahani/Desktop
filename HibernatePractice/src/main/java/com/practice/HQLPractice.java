package com.practice;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class HQLPractice {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        try (Session session = factory.openSession()) {

            Query<Product> query =
                    session.createQuery("FROM Product", Product.class);

            List<Product> products = query.list();

            for (Product product : products) {
                System.out.println(
                        product.getId() + " | " +
                        product.getName() + " | " +
                        product.getPrice()
                );
            }

        } finally {
            factory.close();
        }
    }
}
