package com.example.ecom.repo;

import com.example.ecom.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepo extends JpaRepository<Order, String> {
  List<Order> findByUserIdOrderByCreatedAtDesc(String userId);
}
