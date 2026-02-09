package com.example.ecom.service;

import com.example.ecom.entity.*;
import com.example.ecom.repo.CartItemRepo;
import com.example.ecom.repo.OrderRepo;
import com.example.ecom.repo.ProductRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

  private final OrderRepo orderRepo;
  private final CartItemRepo cartRepo;
  private final ProductRepo productRepo;

  public OrderService(OrderRepo orderRepo, CartItemRepo cartRepo, ProductRepo productRepo) {
    this.orderRepo = orderRepo;
    this.cartRepo = cartRepo;
    this.productRepo = productRepo;
  }

  public List<Order> myOrders(String userId) {
    return orderRepo.findByUserIdOrderByCreatedAtDesc(userId);
  }

  @Transactional
  public Order checkout(String userId) {
    List<CartItem> items = cartRepo.findByUserId(userId);
    if (items.isEmpty()) throw new RuntimeException("Cart is empty");

    Order order = new Order();
    order.setUserId(userId);
    order.setStatus("PLACED");

    for (CartItem ci : items) {
      Product p = productRepo.findById(ci.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
      if (p.getStock() < ci.getQuantity()) throw new RuntimeException("Insufficient stock for " + p.getName());

      p.setStock(p.getStock() - ci.getQuantity());
      productRepo.save(p);

      OrderItem oi = new OrderItem();
      oi.setOrder(order);
      oi.setProductId(p.getId());
      oi.setNameSnapshot(p.getName());
      oi.setPriceSnapshot(p.getPrice());
      oi.setQuantity(ci.getQuantity());
      order.getItems().add(oi);
    }

    Order saved = orderRepo.save(order);
    cartRepo.deleteByUserId(userId);
    return saved;
  }
}
