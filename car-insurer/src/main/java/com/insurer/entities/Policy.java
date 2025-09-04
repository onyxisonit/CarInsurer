package com.insurer.entities;

import java.math.BigDecimal;
public class Policy {
    private String policyId;
    private String customerId;
    private String coverageDetails;
    private BigDecimal premiumAmount;
    private CoverageType coverageType;

    public Policy() {
    }
    
    public Policy(String policyId, String customerId, String coverageDetails, BigDecimal premiumAmount, CoverageType coverageType) {
        this.policyId = policyId;
        this.customerId = customerId;
        this.coverageDetails = coverageDetails;
        this.premiumAmount = premiumAmount;
    }

    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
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

    public CoverageType getCoverageType() {
        return coverageType;
    }

    public void setCoverageType(CoverageType coverageType) {
        this.coverageType = coverageType;
    }
}