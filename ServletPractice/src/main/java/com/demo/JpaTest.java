package com.demo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaTest {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("studentPU");

        EntityManager em = emf.createEntityManager();

        System.out.println("JPA EntityManager created successfully.");

        em.close();
        emf.close();
    }
}