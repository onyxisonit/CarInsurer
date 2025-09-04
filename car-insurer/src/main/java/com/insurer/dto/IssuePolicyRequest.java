package com.insurer.dto;

import java.math.BigDecimal;

import com.insurer.entities.CoverageType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record IssuePolicyRequest(
    @NotBlank String customerId,
    @NotBlank String coverageDetails,
    @NotNull BigDecimal premiumAmount,
    @NotNull CoverageType coverageType
) {}
