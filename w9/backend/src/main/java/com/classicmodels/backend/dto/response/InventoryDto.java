package com.classicmodels.backend.dto.response;

public record InventoryDto(
    String productCode,
    String productName,
    Integer quantityInStock,
    String productLine
) {
}
