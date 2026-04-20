package com.classicmodels.backend.controller;

import com.classicmodels.backend.common.ApiResponse;
import com.classicmodels.backend.security.JwtService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final JwtService jwtService;

  public AuthController(final JwtService jwtService) {
    this.jwtService = jwtService;
  }

  @PostMapping("/login")
  public ApiResponse<String> login(@RequestBody final LoginRequest request) {
    if (!"admin".equals(request.username()) || !"admin".equals(request.password())) {
      return ApiResponse.fail("Invalid credentials");
    }
    return ApiResponse.ok("Login successful", jwtService.generateToken(request.username()));
  }

  public record LoginRequest(@NotBlank String username, @NotBlank String password) {
  }
}
