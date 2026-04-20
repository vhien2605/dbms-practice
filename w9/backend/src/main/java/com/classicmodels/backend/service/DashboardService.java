package com.classicmodels.backend.service;

import com.classicmodels.backend.dto.response.InventoryDto;
import com.classicmodels.backend.dto.response.PivotRowDto;
import com.classicmodels.backend.dto.response.RevenuePointDto;
import com.classicmodels.backend.dto.response.TopProductDto;
import java.util.List;

public interface DashboardService {
  List<RevenuePointDto> revenueByMonth();
  List<TopProductDto> topProducts();
  List<InventoryDto> inventory();
  List<PivotRowDto> pivotByProductLineAndOffice();
  Double lastMonthRevenue();
}
