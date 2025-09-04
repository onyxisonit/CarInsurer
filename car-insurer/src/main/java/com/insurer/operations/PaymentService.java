package com.insurer.operations;

import com.insurer.entities.Payment;
import com.insurer.entities.Policy;
import com.insurer.utils.LoggingUtil;
import com.insurer.utils.DefensiveProgrammingUtil;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private List<Payment> paymentHistory = new ArrayList<>();
    private final PolicyService policyService;

    public PaymentService(PolicyService policyService) {
        this.policyService = policyService;
    }

    public Payment makePayment(String policyId, BigDecimal amount) {
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(policyId, "Policy ID cannot be null or empty");
        DefensiveProgrammingUtil.validatePaymentAmount(amount);

        Policy policy = policyService.getPolicy(policyId);
        DefensiveProgrammingUtil.validatePolicyDetails(policy);

        Payment payment = new Payment();
        payment.setPolicyId(policy.getPolicyId());
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDateTime.now());

        paymentHistory.add(payment);
        LoggingUtil.logInfo("Payment made for policy ID: " + policy.getPolicyId() + ", Amount: " + amount);

        return payment;
    }

    public List<Payment> getPaymentHistory() {
        return paymentHistory;
    }
}