package com.classicmodels.backend.service.impl;

import com.classicmodels.backend.dto.request.OrderSearchRequest;
import com.classicmodels.backend.dto.response.OrderSummaryDto;
import com.classicmodels.backend.repository.OrderRepository;
import com.classicmodels.backend.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {
  private final OrderRepository orderRepository;

  public OrderServiceImpl(final OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  @Override
  public Page<OrderSummaryDto> searchOrders(final OrderSearchRequest request, final Pageable pageable) {
    return orderRepository.searchOrders(
        normalize(request.status()),
        request.fromDate(),
        request.toDate(),
        request.minTotal(),
        request.maxTotal(),
        pageable
    ).map(order -> new OrderSummaryDto(
        order.getOrderNumber(),
        order.getOrderDate(),
        order.getStatus(),
        order.getCustomerName(),
        order.getOrderTotal()
    ));
  }

  private String normalize(final String value) {
    return value == null || value.isBlank() ? null : value;
  }
}
