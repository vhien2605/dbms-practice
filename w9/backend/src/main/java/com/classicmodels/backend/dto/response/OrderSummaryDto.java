package com.classicmodels.backend.dto.response;

import java.time.LocalDate;

public record OrderSummaryDto(
    Integer orderNumber,
    LocalDate orderDate,
    String status,
    String customerName,
    Double orderTotal
) {
}
