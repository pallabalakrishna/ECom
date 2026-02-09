package com.example.ecom.repo;

import com.example.ecom.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface CartItemRepo extends JpaRepository<CartItem, String> {
  List<CartItem> findByUserId(String userId);
  Optional<CartItem> findByUserIdAndProductId(String userId, String productId);
  void deleteByUserId(String userId);
}
