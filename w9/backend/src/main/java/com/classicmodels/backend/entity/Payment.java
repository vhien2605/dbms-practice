package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "payments")
@IdClass(Payment.PaymentId.class)
public class Payment {
  @Id
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "customerNumber")
  private Customer customer;

  @Id
  @Column(name = "checkNumber", nullable = false, length = 50)
  private String checkNumber;

  @Column(name = "paymentDate", nullable = false)
  private LocalDate paymentDate;

  @Column(name = "amount", nullable = false, precision = 10, scale = 2)
  private BigDecimal amount;

  public Customer getCustomer() {
    return customer;
  }

  public void setCustomer(final Customer customer) {
    this.customer = customer;
  }

  public String getCheckNumber() {
    return checkNumber;
  }

  public void setCheckNumber(final String checkNumber) {
    this.checkNumber = checkNumber;
  }

  public LocalDate getPaymentDate() {
    return paymentDate;
  }

  public void setPaymentDate(final LocalDate paymentDate) {
    this.paymentDate = paymentDate;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public void setAmount(final BigDecimal amount) {
    this.amount = amount;
  }

  public static class PaymentId implements Serializable {
    private Integer customer;
    private String checkNumber;

    public Integer getCustomer() {
      return customer;
    }

    public void setCustomer(final Integer customer) {
      this.customer = customer;
    }

    public String getCheckNumber() {
      return checkNumber;
    }

    public void setCheckNumber(final String checkNumber) {
      this.checkNumber = checkNumber;
    }

    @Override
    public boolean equals(final Object o) {
      if (this == o) {
        return true;
      }
      if (o == null || getClass() != o.getClass()) {
        return false;
      }
      final PaymentId paymentId = (PaymentId) o;
      return Objects.equals(customer, paymentId.customer) && Objects.equals(checkNumber, paymentId.checkNumber);
    }

    @Override
    public int hashCode() {
      return Objects.hash(customer, checkNumber);
    }
  }
}
