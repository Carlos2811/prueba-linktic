package com.example.products.service;

import com.example.products.entity.Product;
import com.example.products.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
	private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product create(Product p) { return repo.save(p); }
    public Product findById(UUID id) { return repo.findById(id).orElseThrow(); }
    public List<Product> findAll() { return repo.findAll(); }
    public void delete(UUID id) { repo.deleteById(id); }
}
