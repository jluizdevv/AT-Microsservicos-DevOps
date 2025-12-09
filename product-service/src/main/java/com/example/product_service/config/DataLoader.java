package com.example.product_service.config;

import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Product(null, "Notebook Gamer", 5000.0));
                repository.save(new Product(null, "Mouse Wireless", 150.0));
                repository.save(new Product(null, "Teclado Mecânico", 300.0));
            }
        };
    }
}
