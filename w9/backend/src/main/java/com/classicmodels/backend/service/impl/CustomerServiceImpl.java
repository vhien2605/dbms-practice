package com.classicmodels.backend.service.impl;

import com.classicmodels.backend.dto.request.CustomerSearchRequest;
import com.classicmodels.backend.dto.response.CustomerSummaryDto;
import com.classicmodels.backend.repository.CustomerRepository;
import com.classicmodels.backend.service.CustomerService;
import java.math.BigDecimal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {
  private final CustomerRepository customerRepository;

  public CustomerServiceImpl(final CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  @Override
  public Page<CustomerSummaryDto> searchCustomers(final CustomerSearchRequest request, final Pageable pageable) {
    return customerRepository.searchCustomers(
        normalize(request.keyword()),
        normalize(request.country()),
        pageable
    ).map(customer -> new CustomerSummaryDto(
        customer.getCustomerNumber(),
        customer.getCustomerName(),
        customer.getCountry(),
        toDouble(customer.getCreditLimit())
    ));
  }

  private String normalize(final String value) {
    return value == null || value.isBlank() ? null : value;
  }

  private static Double toDouble(final BigDecimal value) {
    return value == null ? null : value.doubleValue();
  }
}
