package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class OrderDetailId implements Serializable {
  @Column(name = "orderNumber")
  private Integer orderNumber;

  @Column(name = "productCode")
  private String productCode;

  public Integer getOrderNumber() {
    return orderNumber;
  }

  public void setOrderNumber(final Integer orderNumber) {
    this.orderNumber = orderNumber;
  }

  public String getProductCode() {
    return productCode;
  }

  public void setProductCode(final String productCode) {
    this.productCode = productCode;
  }

  @Override
  public boolean equals(final Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    final OrderDetailId that = (OrderDetailId) o;
    return Objects.equals(orderNumber, that.orderNumber) && Objects.equals(productCode, that.productCode);
  }

  @Override
  public int hashCode() {
    return Objects.hash(orderNumber, productCode);
  }
}
