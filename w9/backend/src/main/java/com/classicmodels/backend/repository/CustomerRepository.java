package com.classicmodels.backend.repository;

import com.classicmodels.backend.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {

  @Query("""
      select c
      from Customer c
      where (:keyword is null or lower(c.customerName) like lower(concat('%', :keyword, '%')))
        and (:country is null or lower(c.country) = lower(:country))
      """)
  Page<Customer> searchCustomers(
      @Param("keyword") String keyword,
      @Param("country") String country,
      Pageable pageable
  );

  @Query(value = """
      select c.customerName
      from customers c
      left join payments p on p.customerNumber = c.customerNumber
      group by c.customerNumber, c.customerName, c.creditLimit
      order by (coalesce(c.creditLimit, 0) - coalesce(sum(p.amount), 0)) desc
      limit 1
      """, nativeQuery = true)
  String findTopDebtCustomerName();
}
