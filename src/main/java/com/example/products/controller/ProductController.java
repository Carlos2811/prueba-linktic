package com.example.products.controller;

import com.example.products.entity.Product;
import com.example.products.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
@RestController
@RequestMapping("/api/products")
public class ProductController {
	private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product create(@RequestBody Product p) { return service.create(p); }

    @GetMapping("/{id}")
    public Product get(@PathVariable UUID id) { return service.findById(id); }

    @GetMapping
    public List<Product> list() { return service.findAll(); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) { service.delete(id); }
    
    @GetMapping("/")
    public String home() {
        return "API de productos funcionando 🚀";
    }
}
