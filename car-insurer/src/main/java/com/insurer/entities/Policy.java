package com.insurer.entities;

public class Policy {
    private String policyId;
    private String customerId;
    private String coverageDetails;
    private double premiumAmount;

    public Policy() {
    }
    
    public Policy(String policyId, String customerId, String coverageDetails, double premiumAmount) {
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

    public double getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(double premiumAmount) {
        this.premiumAmount = premiumAmount;
    }
}