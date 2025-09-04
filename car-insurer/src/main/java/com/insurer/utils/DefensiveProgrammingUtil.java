package com.insurer.utils;
import com.insurer.entities.Policy;
import java.math.BigDecimal;

public class DefensiveProgrammingUtil {

    public static void validateNotNull(Object obj, String message) {
        if (obj == null) {
            throw new IllegalArgumentException(message);
        }
    }

    public static void validateStringNotNullOrEmpty(String str, String message) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }

    public static void validatePositiveNumber(BigDecimal number, String message) {
        if (number.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(message);
        }
    }

    public static void validateEmailFormat(String email, String message) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (email == null || !email.matches(emailRegex)) {
            throw new IllegalArgumentException(message);
        }
    }

    public static void validateCustomer(Object customer) {
        validateNotNull(customer, "Customer cannot be null");
    }

    public static void validatePolicyDetails(Object policy) {
        validateNotNull(policy, "Policy cannot be null");
        
        if (!(policy instanceof Policy)) {
            throw new IllegalArgumentException("Invalid policy object");
        }
        Policy p = (Policy) policy;
        if (p.getPolicyId() == null || p.getPolicyId().trim().isEmpty()) {
            throw new IllegalArgumentException("Policy ID cannot be null or empty");
        }

        if (p.getCustomerId() == null || p.getCustomerId().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }

        if (p.getCoverageDetails() == null || p.getCoverageDetails().trim().isEmpty()) {
            throw new IllegalArgumentException("Coverage details cannot be null or empty");
        }

        if (p.getPremiumAmount() == null || p.getPremiumAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Premium amount must be positive");
        }

        if (p.getCoverageType() == null) {
            throw new IllegalArgumentException("Insurance type cannot be null");
        }
        
    }

    public static void validatePaymentAmount(BigDecimal amount) {
        validatePositiveNumber(amount, "Payment amount must be positive");
    }
}