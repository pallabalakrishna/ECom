package com.example.ecom.service;

import com.example.ecom.dto.CartDtos.*;
import com.example.ecom.entity.CartItem;
import com.example.ecom.entity.Product;
import com.example.ecom.repo.CartItemRepo;
import com.example.ecom.repo.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

  private final CartItemRepo cartRepo;
  private final ProductRepo productRepo;

  public CartService(CartItemRepo cartRepo, ProductRepo productRepo) {
    this.cartRepo = cartRepo;
    this.productRepo = productRepo;
  }

  public List<CartItem> getCart(String userId) {
    return cartRepo.findByUserId(userId); 
  }

  public CartItem add(String userId, AddReq req) {
    productRepo.findById(req.productId).orElseThrow(() -> new RuntimeException("Product not found"));

    var existing = cartRepo.findByUserIdAndProductId(userId, req.productId);
    if (existing.isPresent()) {
      CartItem ci = existing.get();
      ci.setQuantity(ci.getQuantity() + req.quantity);
      return cartRepo.save(ci);
    }

    CartItem ci = new CartItem();
    ci.setUserId(userId);
    ci.setProductId(req.productId);
    ci.setQuantity(req.quantity);
    return cartRepo.save(ci);
  }

  public CartItem update(String userId, String cartItemId, UpdateReq req) {
    CartItem ci = cartRepo.findById(cartItemId).orElseThrow(() -> new RuntimeException("Cart item not found"));
    if (!ci.getUserId().equals(userId)) throw new RuntimeException("Forbidden");
    ci.setQuantity(req.quantity);
    return cartRepo.save(ci);
  }

  public void remove(String userId, String cartItemId) {
    CartItem ci = cartRepo.findById(cartItemId).orElseThrow(() -> new RuntimeException("Cart item not found"));
    if (!ci.getUserId().equals(userId)) throw new RuntimeException("Forbidden");
    cartRepo.delete(ci);
  }

  public void clear(String userId) {
    cartRepo.deleteByUserId(userId);
  }
}
