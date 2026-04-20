package com.classicmodels.backend.service;

import com.classicmodels.backend.dto.request.OrderSearchRequest;
import com.classicmodels.backend.dto.response.OrderSummaryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
  Page<OrderSummaryDto> searchOrders(OrderSearchRequest request, Pageable pageable);
}
