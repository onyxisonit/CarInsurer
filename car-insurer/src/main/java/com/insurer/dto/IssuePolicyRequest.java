package com.insurer.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record IssuePolicyRequest(
    @NotBlank String customerId,
    @NotBlank String coverageDetails,
    @NotNull BigDecimal premiumAmount
) {}
