package com.electronicstore.order.controller;

import com.electronicstore.order.entity.OrderTable;
import com.electronicstore.order.repository.OrderTableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderTableRepository repository;

    @GetMapping
    @Cacheable("orders")
    public List<OrderTable> getAll() {
        return repository.findAll();
    }

    @PostMapping
    @CacheEvict(value = "orders", allEntries = true)
    public OrderTable create(@RequestBody OrderTable entity) {
        return repository.save(entity);
    }
}
