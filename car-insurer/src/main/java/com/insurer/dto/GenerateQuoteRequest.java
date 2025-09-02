package com.insurer.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record GenerateQuoteRequest(
    @NotBlank String customerId,
    @NotBlank String coverageDetails,
    @NotNull BigDecimal premiumAmount,
    @NotNull LocalDateTime requestedAt
) {}
