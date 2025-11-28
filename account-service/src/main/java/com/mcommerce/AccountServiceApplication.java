package com.mcommerce;


import com.mcommerce.clients.CustomerRestClient;
import com.mcommerce.entities.AccountType;
import com.mcommerce.entities.BankAccount;
import com.mcommerce.entities.Customer;
import com.mcommerce.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(AccountRepository accountRepository, CustomerRestClient customerRestClient) {
        return args -> {
            List<Customer> customers = customerRestClient.getAllCustomers();

            customers.forEach(c -> {
                for (AccountType type : AccountType.values()) {
                    BankAccount account = BankAccount.builder()
                            .id(UUID.randomUUID().toString())
                            .balance(Math.random() * 70000)
                            .createdAt(LocalDate.now())
                            .type(type)
                            .currency("MAD")
                            .customerId(c.getId())
                            .build();

                    accountRepository.save(account);
                }
            });
        };
    }
}
