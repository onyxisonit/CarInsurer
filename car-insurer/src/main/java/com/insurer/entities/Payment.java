package com.insurer.entities;

import java.time.LocalDateTime;

public class Payment {
    private String paymentId;
    private String policyId;
    private double amount;
    private LocalDateTime paymentDate;

    public Payment() {
    }
    
    public Payment(String paymentId, String policyId, double amount, LocalDateTime paymentDate) {
        this.paymentId = paymentId;
        this.policyId = policyId;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }
}