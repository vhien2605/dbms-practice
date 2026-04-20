package com.classicmodels.backend.service;

import com.classicmodels.backend.dto.request.CustomerSearchRequest;
import com.classicmodels.backend.dto.response.CustomerSummaryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService {
  Page<CustomerSummaryDto> searchCustomers(CustomerSearchRequest request, Pageable pageable);
}
