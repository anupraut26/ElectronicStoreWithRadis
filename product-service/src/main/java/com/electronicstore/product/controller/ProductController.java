package com.electronicstore.product.controller;

import com.electronicstore.product.entity.Product;
import com.electronicstore.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @GetMapping
    @Cacheable("products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @PostMapping
    @CacheEvict(value = "products", allEntries = true)
    public Product createProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }
}
