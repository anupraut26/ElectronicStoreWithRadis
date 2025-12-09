package com.electronicstore.payment.controller;

import com.electronicstore.payment.entity.Payment;
import com.electronicstore.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentRepository repository;

    @GetMapping
    @Cacheable("payments")
    public List<Payment> getAll() {
        return repository.findAll();
    }

    @PostMapping
    @CacheEvict(value = "payments", allEntries = true)
    public Payment create(@RequestBody Payment entity) {
        return repository.save(entity);
    }
}
