package com.classicmodels.backend.controller;

import com.classicmodels.backend.common.ApiResponse;
import com.classicmodels.backend.common.PageMeta;
import com.classicmodels.backend.dto.request.CustomerSearchRequest;
import com.classicmodels.backend.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  private final CustomerService customerService;

  public CustomerController(final CustomerService customerService) {
    this.customerService = customerService;
  }

  @PostMapping("/search")
  public ApiResponse<java.util.List<com.classicmodels.backend.dto.response.CustomerSummaryDto>> search(
      @Valid @RequestBody final CustomerSearchRequest request,
      @PageableDefault(size = 10, sort = "customerNumber", direction = Sort.Direction.ASC) final Pageable pageable
  ) {
    final Page<com.classicmodels.backend.dto.response.CustomerSummaryDto> page = customerService.searchCustomers(request, pageable);
    final PageMeta meta = new PageMeta(
        page.getNumber(),
        page.getSize(),
        page.getTotalElements(),
        page.getTotalPages(),
        pageable.getSort().toString()
    );
    return ApiResponse.ok("Customers loaded", page.getContent(), meta);
  }
}
