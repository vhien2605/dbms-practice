package com.classicmodels.backend.controller;

import com.classicmodels.backend.common.ApiResponse;
import com.classicmodels.backend.common.PageMeta;
import com.classicmodels.backend.dto.request.OrderSearchRequest;
import com.classicmodels.backend.dto.response.OrderSummaryDto;
import com.classicmodels.backend.service.OrderService;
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
@RequestMapping("/api/orders")
public class OrderController {
  private final OrderService orderService;

  public OrderController(final OrderService orderService) {
    this.orderService = orderService;
  }

  @PostMapping("/search")
  public ApiResponse<java.util.List<OrderSummaryDto>> search(
      @Valid @RequestBody final OrderSearchRequest request,
      @PageableDefault(size = 10, sort = "orderDate", direction = Sort.Direction.DESC) final Pageable pageable
  ) {
    final Page<OrderSummaryDto> page = orderService.searchOrders(request, pageable);
    final PageMeta meta = new PageMeta(
        page.getNumber(),
        page.getSize(),
        page.getTotalElements(),
        page.getTotalPages(),
        pageable.getSort().toString()
    );
    return ApiResponse.ok("Orders loaded", page.getContent(), meta);
  }
}
