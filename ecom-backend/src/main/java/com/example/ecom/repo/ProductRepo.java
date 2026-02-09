package com.example.ecom.repo;

import com.example.ecom.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, String> { }
