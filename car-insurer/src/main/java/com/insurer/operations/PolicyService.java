package com.insurer.operations;

import com.insurer.entities.Policy;
import com.insurer.entities.Customer;
import com.insurer.utils.LoggingUtil;
import com.insurer.utils.DefensiveProgrammingUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PolicyService {
    private Map<String, Policy> policies = new HashMap<>();

    public Policy issuePolicy(Customer customer, String coverageDetails, double premiumAmount) {
        DefensiveProgrammingUtil.validateCustomer(customer);
        Policy policy = new Policy();
        policy.setPolicyId(UUID.randomUUID().toString());
        policy.setCustomerId(customer.getId());
        policy.setCoverageDetails(coverageDetails);
        policy.setPremiumAmount(premiumAmount);
        policies.put(policy.getPolicyId(), policy);
        LoggingUtil.logInfo("Policy issued: " + policy);
        return policy;
    }

    public Policy getPolicy(String policyId) {
        DefensiveProgrammingUtil.validatePolicyDetails(policyId);
        Policy policy = policies.get(policyId);
        if (policy == null) {
            LoggingUtil.logWarning("Policy not found: " + policyId);
        } else {
            LoggingUtil.logInfo("Retrieved policy: " + policy);
        }
        return policy;
    }

    public Map<String, Policy> getAllPolicies() {
        return new HashMap<>(policies);
    }
}