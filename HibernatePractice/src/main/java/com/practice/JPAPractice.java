package com.practice;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAPractice {

    public static void main(String[] args) {

        EntityManagerFactory factory =
                Persistence.createEntityManagerFactory("HibernatePracticePU");

        try {
            EntityManager em = factory.createEntityManager();

            try {
                Product product = em.find(Product.class, 1);

                if (product != null) {
                    System.out.println("Product: " + product.getName());
                    System.out.println("Price: " + product.getPrice());
                } else {
                    System.out.println("Product with ID 1 not found.");
                }
            } finally {
                em.close();
            }
        } finally {
            factory.close();
        }
    }
}