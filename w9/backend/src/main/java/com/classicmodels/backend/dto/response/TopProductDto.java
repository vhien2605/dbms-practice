package com.classicmodels.backend.dto.response;

public record TopProductDto(
    String productCode,
    String productName,
    Long quantitySold,
    Double revenue
) {
}
