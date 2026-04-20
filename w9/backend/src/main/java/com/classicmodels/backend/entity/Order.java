package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "orders")
public class Order {
  @Id
  @Column(name = "orderNumber")
  private Integer orderNumber;

  @Column(name = "orderDate", nullable = false)
  private LocalDate orderDate;

  @Column(name = "requiredDate", nullable = false)
  private LocalDate requiredDate;

  @Column(name = "shippedDate")
  private LocalDate shippedDate;

  @Column(name = "status", nullable = false, length = 15)
  private String status;

  @Lob
  @Column(name = "comments", columnDefinition = "TEXT")
  private String comments;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "customerNumber", nullable = false)
  private Customer customer;

  public Integer getOrderNumber() {
    return orderNumber;
  }

  public void setOrderNumber(final Integer orderNumber) {
    this.orderNumber = orderNumber;
  }

  public LocalDate getOrderDate() {
    return orderDate;
  }

  public void setOrderDate(final LocalDate orderDate) {
    this.orderDate = orderDate;
  }

  public LocalDate getRequiredDate() {
    return requiredDate;
  }

  public void setRequiredDate(final LocalDate requiredDate) {
    this.requiredDate = requiredDate;
  }

  public LocalDate getShippedDate() {
    return shippedDate;
  }

  public void setShippedDate(final LocalDate shippedDate) {
    this.shippedDate = shippedDate;
  }

  public String getStatus() {
    return status;
  }

  public void setStatus(final String status) {
    this.status = status;
  }

  public String getComments() {
    return comments;
  }

  public void setComments(final String comments) {
    this.comments = comments;
  }

  public Customer getCustomer() {
    return customer;
  }

  public void setCustomer(final Customer customer) {
    this.customer = customer;
  }
}
