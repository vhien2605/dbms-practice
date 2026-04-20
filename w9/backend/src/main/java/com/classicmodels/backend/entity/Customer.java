package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "customers")
public class Customer {
  @Id
  @Column(name = "customerNumber")
  private Integer customerNumber;

  @Column(name = "customerName", nullable = false, length = 50)
  private String customerName;

  @Column(name = "contactLastName", nullable = false, length = 50)
  private String contactLastName;

  @Column(name = "contactFirstName", nullable = false, length = 50)
  private String contactFirstName;

  @Column(name = "phone", nullable = false, length = 50)
  private String phone;

  @Column(name = "addressLine1", nullable = false, length = 50)
  private String addressLine1;

  @Column(name = "addressLine2", length = 50)
  private String addressLine2;

  @Column(name = "city", nullable = false, length = 50)
  private String city;

  @Column(name = "state", length = 50)
  private String state;

  @Column(name = "postalCode", length = 15)
  private String postalCode;

  @Column(name = "country", nullable = false, length = 50)
  private String country;

  @Column(name = "creditLimit", precision = 10, scale = 2)
  private BigDecimal creditLimit;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "salesRepEmployeeNumber")
  private Employee salesRepEmployee;

  public Integer getCustomerNumber() {
    return customerNumber;
  }

  public void setCustomerNumber(final Integer customerNumber) {
    this.customerNumber = customerNumber;
  }

  public String getCustomerName() {
    return customerName;
  }

  public void setCustomerName(final String customerName) {
    this.customerName = customerName;
  }

  public String getContactLastName() {
    return contactLastName;
  }

  public void setContactLastName(final String contactLastName) {
    this.contactLastName = contactLastName;
  }

  public String getContactFirstName() {
    return contactFirstName;
  }

  public void setContactFirstName(final String contactFirstName) {
    this.contactFirstName = contactFirstName;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(final String phone) {
    this.phone = phone;
  }

  public String getAddressLine1() {
    return addressLine1;
  }

  public void setAddressLine1(final String addressLine1) {
    this.addressLine1 = addressLine1;
  }

  public String getAddressLine2() {
    return addressLine2;
  }

  public void setAddressLine2(final String addressLine2) {
    this.addressLine2 = addressLine2;
  }

  public String getCity() {
    return city;
  }

  public void setCity(final String city) {
    this.city = city;
  }

  public String getState() {
    return state;
  }

  public void setState(final String state) {
    this.state = state;
  }

  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(final String postalCode) {
    this.postalCode = postalCode;
  }

  public String getCountry() {
    return country;
  }

  public void setCountry(final String country) {
    this.country = country;
  }

  public BigDecimal getCreditLimit() {
    return creditLimit;
  }

  public void setCreditLimit(final BigDecimal creditLimit) {
    this.creditLimit = creditLimit;
  }

  public Employee getSalesRepEmployee() {
    return salesRepEmployee;
  }

  public void setSalesRepEmployee(final Employee salesRepEmployee) {
    this.salesRepEmployee = salesRepEmployee;
  }
}
