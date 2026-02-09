package com.example.ecom.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="ECOM_ORDER_ITEMS")
public class OrderItem {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private String id;
  @ManyToOne(optional=false)
  @JoinColumn(name="ORDER_ID")
  private Order order;
  @Column(nullable=false)
  private String productId;
  @Column(nullable=false)
  private String nameSnapshot;
  @Column(nullable=false)
  private BigDecimal priceSnapshot;
  @Column(nullable=false)
  private int quantity;
  public String getId() { return id; }
  public Order getOrder() { return order; }
  public void setOrder(Order order) { this.order = order; }
  public String getProductId() { return productId; }
  public void setProductId(String productId) { this.productId = productId; }
  public String getNameSnapshot() { return nameSnapshot; }
  public void setNameSnapshot(String nameSnapshot) { this.nameSnapshot = nameSnapshot; }
  public BigDecimal getPriceSnapshot() { return priceSnapshot; }
  public void setPriceSnapshot(BigDecimal priceSnapshot) { this.priceSnapshot = priceSnapshot; }
  public int getQuantity() { return quantity; }
  public void setQuantity(int quantity) { this.quantity = quantity; }
}
