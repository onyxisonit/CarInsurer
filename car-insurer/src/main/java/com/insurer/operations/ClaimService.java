package com.insurer.operations;

import com.insurer.utils.LoggingUtil;
import com.insurer.utils.DefensiveProgrammingUtil;

import java.util.HashMap;
import java.util.Map;

public class ClaimService {
    private Map<String, String> claimsDatabase = new HashMap<>();

    public String submitClaim(String policyId, String claimDetails) {
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(policyId, "Policy ID cannot be null or empty");
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(claimDetails, "Claim details cannot be null or empty");

        claimsDatabase.put(policyId, claimDetails);
        LoggingUtil.logInfo("Claim submitted for policy ID: " + policyId);
        return "Claim submitted successfully for policy ID: " + policyId;
    }

    public String checkClaimStatus(String policyId) {
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(policyId, "Policy ID cannot be null or empty");

        if (claimsDatabase.containsKey(policyId)) {
            LoggingUtil.logInfo("Claim status checked for policy ID: " + policyId);
            return "Claim status for policy ID " + policyId + ": " + claimsDatabase.get(policyId);
        } else {
            LoggingUtil.logWarning("No claim found for policy ID: " + policyId);
            return "No claim found for policy ID: " + policyId;
        }
    }
}