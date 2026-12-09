package com.practice;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class SpringDataPractice {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(SpringDataConfig.class)) {

            ProductRepository repository =
                    context.getBean(ProductRepository.class);

            Product product = new Product("Pen", 20.00, null);
            Product savedProduct = repository.save(product);

            System.out.println("Saved product ID: " + savedProduct.getId());

            System.out.println("\nAll Products:");

            repository.findAll().forEach(p ->
                    System.out.println(
                            p.getId() + " | " +
                            p.getName() + " | " +
                            p.getPrice()
                    )
            );
        }
    }
}