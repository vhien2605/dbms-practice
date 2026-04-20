package com.classicmodels.backend.service.impl;

import com.classicmodels.backend.repository.CustomerRepository;
import com.classicmodels.backend.service.ChatbotService;
import com.classicmodels.backend.service.DashboardService;
import org.springframework.stereotype.Service;

@Service
public class ChatbotServiceImpl implements ChatbotService {
  private final DashboardService dashboardService;
  private final CustomerRepository customerRepository;

  public ChatbotServiceImpl(
      final DashboardService dashboardService,
      final CustomerRepository customerRepository
  ) {
    this.dashboardService = dashboardService;
    this.customerRepository = customerRepository;
  }

  @Override
  public String answer(final String question) {
    final String normalized = question.toLowerCase();
    if (normalized.contains("nợ nhiều nhất") || normalized.contains("highest debt")) {
      final String customerName = customerRepository.findTopDebtCustomerName();
      return customerName == null
          ? "Hiện chưa có dữ liệu công nợ."
          : "Khách hàng đang có công nợ cao nhất là: " + customerName;
    }
    if (normalized.contains("tháng trước") || normalized.contains("last month")) {
      final Double revenue = dashboardService.lastMonthRevenue();
      return "Doanh số tháng trước là: " + String.format("%,.2f", revenue == null ? 0D : revenue);
    }
    return "Mình chưa hiểu câu hỏi. Bạn có thể hỏi về công nợ hoặc doanh số tháng trước.";
  }
}
