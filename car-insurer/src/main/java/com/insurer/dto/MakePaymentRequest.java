package com.insurer.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MakePaymentRequest(
    @NotBlank String policyId,
    @NotNull @Positive BigDecimal amount,
    @NotBlank LocalDateTime paymentDate
) {}