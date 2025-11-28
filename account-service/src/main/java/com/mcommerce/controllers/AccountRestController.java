package com.mcommerce.controllers;






import com.mcommerce.clients.CustomerRestClient;
import com.mcommerce.entities.BankAccount;
import com.mcommerce.entities.Customer;
import com.mcommerce.repository.AccountRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AccountRestController {

    private final AccountRepository accountRepository;
    private final CustomerRestClient customerRestClient;

    public AccountRestController(AccountRepository accountRepository, CustomerRestClient customerRestClient) {
        this.accountRepository = accountRepository;
        this.customerRestClient = customerRestClient;
    }

    @GetMapping("/accounts")
    public List<BankAccount> listAccounts() {
        return accountRepository.findAll();
    }

    @GetMapping("/accounts/{id}")
    public ResponseEntity<?> accountById(@PathVariable String id) {
        BankAccount account = accountRepository.findById(id).orElse(null);

        if (account == null) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Account not found"));
        }

        Customer customer = customerRestClient.getCustomerById(account.getCustomerId());
        account.setCustomer(customer);

        return ResponseEntity.ok(account);
    }
}
