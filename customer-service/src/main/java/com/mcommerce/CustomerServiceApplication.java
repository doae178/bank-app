package com.mcommerce;


import com.mcommerce.entities.Customer;
import com.mcommerce.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(new Customer(null, "Mohammadi", "Imane", "imane@gmail.com"));
            customerRepository.save(new Customer(null, "Ismaili", "Aymane", "aymane@gmail.com"));
        };
    }
}
