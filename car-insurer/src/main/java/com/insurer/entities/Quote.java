package com.insurer.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Quote {
    private String quoteId;
    private String customerId;
    private String coverageDetails;
    private BigDecimal premiumAmount;
    private LocalDateTime createdAt;
    private CoverageType coverageType;

    public Quote() {
    }

    public Quote(String quoteId, String customerId, String coverageDetails, BigDecimal premiumAmount, LocalDateTime createdAt, CoverageType coverageType) {
        this.quoteId = quoteId;
        this.customerId = customerId;
        this.coverageDetails = coverageDetails;
        this.premiumAmount = premiumAmount;
        this.createdAt = createdAt;
    }

    public String getQuoteId() {
        return quoteId;
    }

    public void setQuoteId(String quoteId) {
        this.quoteId = quoteId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCoverageDetails() {
        return coverageDetails;
    }

    public void setCoverageDetails(String coverageDetails) {
        this.coverageDetails = coverageDetails;
    }

    public BigDecimal getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(BigDecimal premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public CoverageType getCoverageType() {
        return coverageType;
    }

    public void setCoverageType(CoverageType coverageType) {
        this.coverageType = coverageType;
    }
}
