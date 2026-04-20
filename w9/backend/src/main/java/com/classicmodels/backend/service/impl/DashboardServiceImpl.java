package com.classicmodels.backend.service.impl;

import com.classicmodels.backend.dto.response.InventoryDto;
import com.classicmodels.backend.dto.response.PivotRowDto;
import com.classicmodels.backend.dto.response.RevenuePointDto;
import com.classicmodels.backend.dto.response.TopProductDto;
import com.classicmodels.backend.repository.OrderRepository;
import com.classicmodels.backend.repository.ProductRepository;
import com.classicmodels.backend.service.DashboardService;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DashboardServiceImpl implements DashboardService {
  private final OrderRepository orderRepository;
  private final ProductRepository productRepository;

  public DashboardServiceImpl(
      final OrderRepository orderRepository,
      final ProductRepository productRepository
  ) {
    this.orderRepository = orderRepository;
    this.productRepository = productRepository;
  }

  @Override
  public List<RevenuePointDto> revenueByMonth() {
    return orderRepository.getRevenueByMonth().stream()
        .map(row -> new RevenuePointDto(row.getYear(), row.getMonth(), row.getRevenue()))
        .toList();
  }

  @Override
  public List<TopProductDto> topProducts() {
    return productRepository.findTopSellingProducts().stream()
        .map(row -> new TopProductDto(row.getProductCode(), row.getProductName(), row.getQuantitySold(), row.getRevenue()))
        .toList();
  }

  @Override
  public List<InventoryDto> inventory() {
    return productRepository.findInventorySnapshot().stream()
        .map(row -> new InventoryDto(row.getProductCode(), row.getProductName(), row.getQuantityInStock(), row.getProductLine()))
        .toList();
  }

  @Override
  public List<PivotRowDto> pivotByProductLineAndOffice() {
    return productRepository.revenuePivotProductLineOffice().stream()
        .map(row -> new PivotRowDto(row.getProductLine(), row.getOfficeCode(), row.getOfficeCity(), row.getRevenue()))
        .toList();
  }

  @Override
  public Double lastMonthRevenue() {
    final LocalDate now = LocalDate.now();
    final LocalDate from = now.minusMonths(1).withDayOfMonth(1);
    final LocalDate to = from.withDayOfMonth(from.lengthOfMonth());
    return orderRepository.revenueBetween(from, to);
  }
}
