package com.example.ecom.controller;

import com.example.ecom.entity.Order;
import com.example.ecom.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins="http://localhost:4200")
public class OrderController {

  private final OrderService orders;

  public OrderController(OrderService orders) {
    this.orders = orders;
  }

  private String uid(Authentication a) {
    return (String) a.getPrincipal();
  }

  @GetMapping("/my")
  public List<Order> my(Authentication a) {
    return orders.myOrders(uid(a));
  }

  @PostMapping("/checkout")
  public Order checkout(Authentication a) {
    return orders.checkout(uid(a));
  }
}
