package com.example.ecom.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ECOM_PRODUCTS")
public class Product {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;

  @Column(nullable=false)
  private String name;

  @Column(length=2000)
  private String description;

  @Column(nullable=false)
  private BigDecimal price;

  @Column(nullable=false)
  private int stock;

  private String category;
  private String imageUrl;

  public String getId() { return id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }

  public BigDecimal getPrice() { return price; }
  public void setPrice(BigDecimal price) { this.price = price; }

  public int getStock() { return stock; }
  public void setStock(int stock) { this.stock = stock; }

  public String getCategory() { return category; }
  public void setCategory(String category) { this.category = category; }

  public String getImageUrl() { return imageUrl; }
  public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
