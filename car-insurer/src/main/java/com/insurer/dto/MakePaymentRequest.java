package com.insurer.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public record MakePaymentRequest(
    @NotBlank String policyId,
    @NotBlank BigDecimal amount,
    @NotBlank LocalDateTime paymentDate
) {}