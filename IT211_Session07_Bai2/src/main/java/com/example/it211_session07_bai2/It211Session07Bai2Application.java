package com.example.it211_session07_bai2;

import com.example.it211_session07_bai2.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class It211Session07Bai2Application {
    public static void main(String[] args) {
        SpringApplication.run(It211Session07Bai2Application.class, args);
    }
    @Bean
    CommandLineRunner run(ProductService productService) {
        return args -> {productService.addProduct("Laptop Gaming");};
    }
}