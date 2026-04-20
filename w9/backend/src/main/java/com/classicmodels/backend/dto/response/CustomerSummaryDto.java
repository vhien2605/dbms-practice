package com.classicmodels.backend.dto.response;

public record CustomerSummaryDto(
    Integer customerNumber,
    String customerName,
    String country,
    Double creditLimit
) {
}
