package com.classicmodels.backend.dto.response;

public record PivotRowDto(
    String productLine,
    String officeCode,
    String officeCity,
    Double revenue
) {
}
