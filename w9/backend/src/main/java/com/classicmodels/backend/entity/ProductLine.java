package com.classicmodels.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "productlines")
public class ProductLine {
  @Id
  @Column(name = "productLine", nullable = false, length = 50)
  private String productLine;

  @Column(name = "textDescription", length = 4000)
  private String textDescription;

  @Lob
  @Column(name = "htmlDescription", columnDefinition = "MEDIUMTEXT")
  private String htmlDescription;

  @Lob
  @Column(name = "image", columnDefinition = "MEDIUMBLOB")
  private byte[] image;

  public String getProductLine() {
    return productLine;
  }

  public void setProductLine(final String productLine) {
    this.productLine = productLine;
  }

  public String getTextDescription() {
    return textDescription;
  }

  public void setTextDescription(final String textDescription) {
    this.textDescription = textDescription;
  }

  public String getHtmlDescription() {
    return htmlDescription;
  }

  public void setHtmlDescription(final String htmlDescription) {
    this.htmlDescription = htmlDescription;
  }

  public byte[] getImage() {
    return image;
  }

  public void setImage(final byte[] image) {
    this.image = image;
  }
}
