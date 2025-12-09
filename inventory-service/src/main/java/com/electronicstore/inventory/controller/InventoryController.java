package com.electronicstore.inventory.controller;

import com.electronicstore.inventory.entity.Inventory;
import com.electronicstore.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryRepository repository;

    @GetMapping
    @Cacheable("inventory")
    public List<Inventory> getAll() {
        return repository.findAll();
    }

    @PostMapping
    @CacheEvict(value = "inventory", allEntries = true)
    public Inventory create(@RequestBody Inventory entity) {
        return repository.save(entity);
    }
}
