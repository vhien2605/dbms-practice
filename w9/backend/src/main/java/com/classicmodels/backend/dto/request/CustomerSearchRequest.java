package com.classicmodels.backend.dto.request;

import jakarta.validation.constraints.Min;
import java.time.LocalDate;

public record CustomerSearchRequest(
    String keyword,
    String country,
    LocalDate fromDate,
    LocalDate toDate,
    @Min(0) Double minRevenue,
    @Min(0) Double maxRevenue
) {
}
