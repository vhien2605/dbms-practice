package com.classicmodels.backend.repository;

import com.classicmodels.backend.entity.Order;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, Integer> {

  interface RevenueProjection {
    Integer getYear();
    Integer getMonth();
    Double getRevenue();
  }

  interface OrderSummaryProjection {
    Integer getOrderNumber();
    LocalDate getOrderDate();
    String getStatus();
    String getCustomerName();
    Double getOrderTotal();
  }

  @Query(value = """
      select
        o.orderNumber as orderNumber,
        o.orderDate as orderDate,
        o.status as status,
        c.customerName as customerName,
        sum(od.quantityOrdered * od.priceEach) as orderTotal
      from orders o
      join customers c on c.customerNumber = o.customerNumber
      join orderdetails od on od.orderNumber = o.orderNumber
      where (:status is null or o.status = :status)
        and (:fromDate is null or o.orderDate >= :fromDate)
        and (:toDate is null or o.orderDate <= :toDate)
      group by o.orderNumber, o.orderDate, o.status, c.customerName
      having (:minTotal is null or sum(od.quantityOrdered * od.priceEach) >= :minTotal)
        and (:maxTotal is null or sum(od.quantityOrdered * od.priceEach) <= :maxTotal)
      """,
      countQuery = """
          select count(*) from (
            select o.orderNumber
            from orders o
            join orderdetails od on od.orderNumber = o.orderNumber
            where (:status is null or o.status = :status)
              and (:fromDate is null or o.orderDate >= :fromDate)
              and (:toDate is null or o.orderDate <= :toDate)
            group by o.orderNumber
            having (:minTotal is null or sum(od.quantityOrdered * od.priceEach) >= :minTotal)
              and (:maxTotal is null or sum(od.quantityOrdered * od.priceEach) <= :maxTotal)
          ) x
          """,
      nativeQuery = true)
  Page<OrderSummaryProjection> searchOrders(
      @Param("status") String status,
      @Param("fromDate") LocalDate fromDate,
      @Param("toDate") LocalDate toDate,
      @Param("minTotal") Double minTotal,
      @Param("maxTotal") Double maxTotal,
      Pageable pageable
  );

  @Query(value = """
      select
        year(o.orderDate) as year,
        month(o.orderDate) as month,
        sum(od.quantityOrdered * od.priceEach) as revenue
      from orders o
      join orderdetails od on od.orderNumber = o.orderNumber
      group by year(o.orderDate), month(o.orderDate)
      order by year(o.orderDate), month(o.orderDate)
      """, nativeQuery = true)
  java.util.List<RevenueProjection> getRevenueByMonth();

  @Query(value = """
      select sum(od.quantityOrdered * od.priceEach)
      from orders o
      join orderdetails od on od.orderNumber = o.orderNumber
      where o.orderDate >= :fromDate and o.orderDate <= :toDate
      """, nativeQuery = true)
  Double revenueBetween(@Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);
}
