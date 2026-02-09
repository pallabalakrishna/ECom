package com.example.ecom.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="ECOM_ORDERS")
public class Order {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(name="USER_ID", nullable=false)
  private String userId;

  @Column(nullable=false)
  private String status; // PLACED, SHIPPED, DELIVERED

  @Column(nullable=false)
  private Instant createdAt = Instant.now();

  @OneToMany(mappedBy="order", cascade=CascadeType.ALL, orphanRemoval=true)
  private List<OrderItem> items = new ArrayList<>();

  public String getId() { return id; }

  public String getUserId() { return userId; }
  public void setUserId(String userId) { this.userId = userId; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }

  public Instant getCreatedAt() { return createdAt; }

  public List<OrderItem> getItems() { return items; }
}
