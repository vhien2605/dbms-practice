package com.classicmodels.backend.controller;

import com.classicmodels.backend.common.ApiResponse;
import com.classicmodels.backend.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
  private final DashboardService dashboardService;

  public DashboardController(final DashboardService dashboardService) {
    this.dashboardService = dashboardService;
  }

  @GetMapping("/revenue-by-month")
  public ApiResponse<java.util.List<com.classicmodels.backend.dto.response.RevenuePointDto>> revenueByMonth() {
    return ApiResponse.ok("Revenue loaded", dashboardService.revenueByMonth());
  }

  @GetMapping("/top-products")
  public ApiResponse<java.util.List<com.classicmodels.backend.dto.response.TopProductDto>> topProducts() {
    return ApiResponse.ok("Top products loaded", dashboardService.topProducts());
  }

  @GetMapping("/inventory")
  public ApiResponse<java.util.List<com.classicmodels.backend.dto.response.InventoryDto>> inventory() {
    return ApiResponse.ok("Inventory loaded", dashboardService.inventory());
  }

  @GetMapping("/pivot")
  public ApiResponse<java.util.List<com.classicmodels.backend.dto.response.PivotRowDto>> pivot() {
    return ApiResponse.ok("Pivot loaded", dashboardService.pivotByProductLineAndOffice());
  }
}
