package com.insurer.dto;

import com.insurer.entities.ClaimStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubmitClaimRequest(
    @NotBlank String policyId,
    @NotBlank String coverageDetails,
    @NotBlank String description,
    @NotNull ClaimStatus status
) {}
