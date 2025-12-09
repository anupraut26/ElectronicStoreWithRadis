package com.electronicstore.customer.controller;

import com.electronicstore.customer.entity.Customer;
import com.electronicstore.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerRepository repository;

    @GetMapping
    @Cacheable("customers")
    public List<Customer> getAll() {
        return repository.findAll();
    }

    @PostMapping
    @CacheEvict(value = "customers", allEntries = true)
    public Customer create(@RequestBody Customer entity) {
        return repository.save(entity);
    }
}
