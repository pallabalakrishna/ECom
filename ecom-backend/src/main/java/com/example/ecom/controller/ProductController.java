package com.example.ecom.controller;

import com.example.ecom.entity.Product;
import com.example.ecom.repo.ProductRepo;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins="http://localhost:4200")
public class ProductController {

  private final ProductRepo repo;

  public ProductController(ProductRepo repo) {
    this.repo = repo;
  }

  @GetMapping
  public Page<Product> list(@RequestParam(defaultValue="0") int page,
                            @RequestParam(defaultValue="12") int size) {
    return repo.findAll(PageRequest.of(page, size, Sort.by("name").ascending()));
  }

  @GetMapping("/{id}")
  public Product get(@PathVariable String id) {
    return repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
  }
}
