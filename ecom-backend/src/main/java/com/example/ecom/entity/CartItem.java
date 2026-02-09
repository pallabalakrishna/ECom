package com.example.ecom.entity;

import jakarta.persistence.*;

@Entity
@Table(
  name = "ECOM_CART_ITEMS",
  uniqueConstraints = @UniqueConstraint(columnNames = {"USER_ID","PRODUCT_ID"})
)
public class CartItem {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name="USER_ID", nullable=false)
  private String userId;

  @Column(name="PRODUCT_ID", nullable=false)
  private String productId;

  @Column(nullable=false)
  private int quantity;

  public String getId() { return id; }

  public String getUserId() { return userId; }
  public void setUserId(String userId) { this.userId = userId; }

  public String getProductId() { return productId; }
  public void setProductId(String productId) { this.productId = productId; }

  public int getQuantity() { return quantity; }
  public void setQuantity(int quantity) { this.quantity = quantity; }
}
