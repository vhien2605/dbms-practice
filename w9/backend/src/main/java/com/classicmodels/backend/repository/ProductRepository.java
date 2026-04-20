package com.classicmodels.backend.repository;

import com.classicmodels.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, String> {

  interface TopProductProjection {
    String getProductCode();
    String getProductName();
    Long getQuantitySold();
    Double getRevenue();
  }

  interface InventoryProjection {
    String getProductCode();
    String getProductName();
    Integer getQuantityInStock();
    String getProductLine();
  }

  interface PivotProjection {
    String getProductLine();
    String getOfficeCode();
    String getOfficeCity();
    Double getRevenue();
  }

  @Query(value = """
      select
        p.productCode as productCode,
        p.productName as productName,
        sum(od.quantityOrdered) as quantitySold,
        sum(od.quantityOrdered * od.priceEach) as revenue
      from products p
      join orderdetails od on od.productCode = p.productCode
      group by p.productCode, p.productName
      order by quantitySold desc
      limit 10
      """, nativeQuery = true)
  java.util.List<TopProductProjection> findTopSellingProducts();

  @Query(value = """
      select
        p.productCode as productCode,
        p.productName as productName,
        p.quantityInStock as quantityInStock,
        p.productLine as productLine
      from products p
      order by p.quantityInStock asc
      """, nativeQuery = true)
  java.util.List<InventoryProjection> findInventorySnapshot();

  @Query(value = """
      select
        pl.productLine as productLine,
        o.officeCode as officeCode,
        o.city as officeCity,
        sum(od.quantityOrdered * od.priceEach) as revenue
      from orderdetails od
      join products p on p.productCode = od.productCode
      join productlines pl on pl.productLine = p.productLine
      join orders ord on ord.orderNumber = od.orderNumber
      join customers c on c.customerNumber = ord.customerNumber
      join employees e on e.employeeNumber = c.salesRepEmployeeNumber
      join offices o on o.officeCode = e.officeCode
      group by pl.productLine, o.officeCode, o.city
      order by pl.productLine, o.officeCode
      """, nativeQuery = true)
  java.util.List<PivotProjection> revenuePivotProductLineOffice();
}
