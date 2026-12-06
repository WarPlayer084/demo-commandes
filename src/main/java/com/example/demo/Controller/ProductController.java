package com.example.demo.Controller;

import com.example.demo.Entity.Product;
import com.example.demo.Services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/products") @RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping public List<Product> getAll() { return productService.getAll(); }
    @GetMapping("/{id}") public Product getById(@PathVariable Long id) { return productService.getById(id); }
    @PostMapping public Product create(@RequestBody Product product) { return productService.create(product); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) { productService.delete(id); }
}