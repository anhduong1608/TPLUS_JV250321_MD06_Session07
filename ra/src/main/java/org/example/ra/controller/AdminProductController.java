package org.example.ra.controller;

import org.example.ra.model.entity.Product;
import org.example.ra.repo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
public class AdminProductController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/findAll")
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @PostMapping("/addProduct")
    public Product add(@RequestBody Product p) {
        return productRepository.save(p);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p) {
        p.setId(id);
        return productRepository.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}
