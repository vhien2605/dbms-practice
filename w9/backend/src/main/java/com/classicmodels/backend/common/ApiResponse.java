package com.classicmodels.backend.common;

import java.time.Instant;

public record ApiResponse<T>(
    boolean success,
    String message,
    T data,
    Object meta,
    Instant timestamp
) {
  public static <T> ApiResponse<T> ok(final String message, final T data, final Object meta) {
    return new ApiResponse<>(true, message, data, meta, Instant.now());
  }

  public static <T> ApiResponse<T> ok(final String message, final T data) {
    return new ApiResponse<>(true, message, data, null, Instant.now());
  }

  public static <T> ApiResponse<T> fail(final String message) {
    return new ApiResponse<>(false, message, null, null, Instant.now());
  }

  public static <T> ApiResponse<T> fail(final String message, final T data) {
    return new ApiResponse<>(false, message, data, null, Instant.now());
  }
}
