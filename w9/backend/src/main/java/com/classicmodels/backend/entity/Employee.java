package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class Employee {
  @Id
  @Column(name = "employeeNumber")
  private Integer employeeNumber;

  @Column(name = "lastName", nullable = false, length = 50)
  private String lastName;

  @Column(name = "firstName", nullable = false, length = 50)
  private String firstName;

  @Column(name = "extension", nullable = false, length = 10)
  private String extension;

  @Column(name = "email", nullable = false, length = 100)
  private String email;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "officeCode")
  private Office office;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reportsTo")
  private Employee reportsTo;

  @Column(name = "jobTitle", nullable = false, length = 50)
  private String jobTitle;

  public Integer getEmployeeNumber() {
    return employeeNumber;
  }

  public void setEmployeeNumber(final Integer employeeNumber) {
    this.employeeNumber = employeeNumber;
  }

  public String getLastName() {
    return lastName;
  }

  public void setLastName(final String lastName) {
    this.lastName = lastName;
  }

  public String getFirstName() {
    return firstName;
  }

  public void setFirstName(final String firstName) {
    this.firstName = firstName;
  }

  public String getExtension() {
    return extension;
  }

  public void setExtension(final String extension) {
    this.extension = extension;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(final String email) {
    this.email = email;
  }

  public Office getOffice() {
    return office;
  }

  public void setOffice(final Office office) {
    this.office = office;
  }

  public Employee getReportsTo() {
    return reportsTo;
  }

  public void setReportsTo(final Employee reportsTo) {
    this.reportsTo = reportsTo;
  }

  public String getJobTitle() {
    return jobTitle;
  }

  public void setJobTitle(final String jobTitle) {
    this.jobTitle = jobTitle;
  }
}
