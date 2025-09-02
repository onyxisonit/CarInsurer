package com.insurer.entities;

import java.time.LocalDateTime;

public class Claim {
    private String claimId;
    private String policyId;
    private String description;
    private ClaimStatus status;
    private LocalDateTime createdAt;

    public Claim() {
    }

    public Claim(String claimId, String policyId, String description, ClaimStatus status) {
        this.claimId = claimId;
        this.policyId = policyId;
        this.description = description;
        this.status = status;
    }

    public String getClaimId() {
        return claimId;
    }

    public void setClaimId(String claimId) {
        this.claimId = claimId;
    }

    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
}
