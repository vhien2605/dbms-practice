package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
  @Id
  @Column(name = "productCode", nullable = false, length = 15)
  private String productCode;

  @Column(name = "productName", nullable = false, length = 70)
  private String productName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "productLine", nullable = false)
  private ProductLine productLine;

  @Column(name = "productScale", nullable = false, length = 10)
  private String productScale;

  @Column(name = "productVendor", nullable = false, length = 50)
  private String productVendor;

  @Lob
  @Column(name = "productDescription", nullable = false, columnDefinition = "TEXT")
  private String productDescription;

  @Column(name = "quantityInStock", nullable = false)
  private Short quantityInStock;

  @Column(name = "buyPrice", nullable = false, precision = 10, scale = 2)
  private BigDecimal buyPrice;

  @Column(name = "MSRP", nullable = false, precision = 10, scale = 2)
  private BigDecimal msrp;

  public String getProductCode() {
    return productCode;
  }

  public void setProductCode(final String productCode) {
    this.productCode = productCode;
  }

  public String getProductName() {
    return productName;
  }

  public void setProductName(final String productName) {
    this.productName = productName;
  }

  public ProductLine getProductLine() {
    return productLine;
  }

  public void setProductLine(final ProductLine productLine) {
    this.productLine = productLine;
  }

  public String getProductScale() {
    return productScale;
  }

  public void setProductScale(final String productScale) {
    this.productScale = productScale;
  }

  public String getProductVendor() {
    return productVendor;
  }

  public void setProductVendor(final String productVendor) {
    this.productVendor = productVendor;
  }

  public String getProductDescription() {
    return productDescription;
  }

  public void setProductDescription(final String productDescription) {
    this.productDescription = productDescription;
  }

  public Short getQuantityInStock() {
    return quantityInStock;
  }

  public void setQuantityInStock(final Short quantityInStock) {
    this.quantityInStock = quantityInStock;
  }

  public BigDecimal getBuyPrice() {
    return buyPrice;
  }

  public void setBuyPrice(final BigDecimal buyPrice) {
    this.buyPrice = buyPrice;
  }

  public BigDecimal getMsrp() {
    return msrp;
  }

  public void setMsrp(final BigDecimal msrp) {
    this.msrp = msrp;
  }
}
