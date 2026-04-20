package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "orderdetails")
public class OrderDetail {
  @EmbeddedId
  private OrderDetailId id;

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("orderNumber")
  @JoinColumn(name = "orderNumber")
  private Order order;

  @ManyToOne(fetch = FetchType.LAZY)
  @MapsId("productCode")
  @JoinColumn(name = "productCode")
  private Product product;

  @Column(name = "orderLineNumber", nullable = false)
  private Short orderLineNumber;

  @Column(name = "quantityOrdered", nullable = false)
  private Integer quantityOrdered;

  @Column(name = "priceEach", nullable = false, precision = 10, scale = 2)
  private BigDecimal priceEach;

  public OrderDetailId getId() {
    return id;
  }

  public void setId(final OrderDetailId id) {
    this.id = id;
  }

  public Order getOrder() {
    return order;
  }

  public void setOrder(final Order order) {
    this.order = order;
  }

  public Product getProduct() {
    return product;
  }

  public void setProduct(final Product product) {
    this.product = product;
  }

  public Short getOrderLineNumber() {
    return orderLineNumber;
  }

  public void setOrderLineNumber(final Short orderLineNumber) {
    this.orderLineNumber = orderLineNumber;
  }

  public Integer getQuantityOrdered() {
    return quantityOrdered;
  }

  public void setQuantityOrdered(final Integer quantityOrdered) {
    this.quantityOrdered = quantityOrdered;
  }

  public BigDecimal getPriceEach() {
    return priceEach;
  }

  public void setPriceEach(final BigDecimal priceEach) {
    this.priceEach = priceEach;
  }
}
