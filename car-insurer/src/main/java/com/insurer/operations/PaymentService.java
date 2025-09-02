package com.insurer.operations;

import com.insurer.entities.Payment;
import com.insurer.entities.Policy;
import com.insurer.utils.LoggingUtil;
import com.insurer.utils.DefensiveProgrammingUtil;

import java.util.ArrayList;
import java.util.List;

public class PaymentService {
    private List<Payment> paymentHistory = new ArrayList<>();

    public void makePayment(Policy policy, double amount) {
        DefensiveProgrammingUtil.validatePolicy(policy);
        DefensiveProgrammingUtil.validatePaymentAmount(amount);

        Payment payment = new Payment();
        payment.setPolicyId(policy.getPolicyId());
        payment.setAmount(amount);
        payment.setPaymentDate(java.time.LocalDateTime.now());

        paymentHistory.add(payment);
        LoggingUtil.logInfo("Payment made for policy ID: " + policy.getPolicyId() + ", Amount: " + amount);
    }

    public List<Payment> getPaymentHistory() {
        return paymentHistory;
    }
}