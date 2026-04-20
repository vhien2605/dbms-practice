package com.classicmodels.backend.dto.response;

public record RevenuePointDto(
    Integer year,
    Integer month,
    Double revenue
) {
}
