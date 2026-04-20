package com.classicmodels.backend.dto.request;

import jakarta.validation.constraints.Min;
import java.time.LocalDate;

public record OrderSearchRequest(
    String status,
    LocalDate fromDate,
    LocalDate toDate,
    @Min(0) Double minTotal,
    @Min(0) Double maxTotal
) {
}
