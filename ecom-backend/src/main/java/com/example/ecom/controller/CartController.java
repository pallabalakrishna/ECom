package com.example.ecom.controller;

import com.example.ecom.dto.CartDtos.*;
import com.example.ecom.entity.CartItem;
import com.example.ecom.service.CartService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins="http://localhost:4200")
public class CartController {

  private final CartService cart;

  public CartController(CartService cart) {
    this.cart = cart;
  }

  private String uid(Authentication a) {
    return (String) a.getPrincipal();
  }

  @GetMapping
  public List<CartItem> get(Authentication a) {
    return cart.getCart(uid(a));
  }

  @PostMapping("/items")
  public CartItem add(Authentication a, @Valid @RequestBody AddReq req) {
    return cart.add(uid(a), req);
  }

  @PutMapping("/items/{id}")
  public CartItem update(Authentication a, @PathVariable String id, @Valid @RequestBody UpdateReq req) {
    return cart.update(uid(a), id, req);
  }

  @DeleteMapping("/items/{id}")
  public void remove(Authentication a, @PathVariable String id) {
    cart.remove(uid(a), id);
  }

  @DeleteMapping
  public void clear(Authentication a) {
    cart.clear(uid(a));
  }
}
