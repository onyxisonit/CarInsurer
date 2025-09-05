package com.insurer.dto;

import java.math.BigDecimal;

import com.insurer.entities.CoverageType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record IssuePolicyRequest(
    @NotBlank String customerId,
    @NotBlank String coverageDetails,
    @NotNull @Positive BigDecimal premiumAmount,
    @NotNull CoverageType coverageType
) {}
