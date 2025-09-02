package com.insurer.operations;

import com.insurer.utils.LoggingUtil;
import com.insurer.entities.Claim;
import com.insurer.entities.ClaimStatus;
import com.insurer.utils.DefensiveProgrammingUtil;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class ClaimService {
    private Map<String, List<Claim>> claimsByPolicy = new ConcurrentHashMap<>();

    public Claim submitClaim(String policyId, String description) {
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(policyId, "Policy ID cannot be null or empty");
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(description, "Description cannot be null or empty");

       Claim claim = new Claim();
       claim.setClaimId(UUID.randomUUID().toString());
       claim.setPolicyId(policyId);
       claim.setDescription(description);
       claim.setStatus(ClaimStatus.FILED);
       claim.setCreatedAt(LocalDateTime.now());

       claimsByPolicy.computeIfAbsent(policyId, k -> new ArrayList<>()).add(claim);
       LoggingUtil.logInfo("Claim submitted: " + claim.getClaimId() + " for policy ID: " + policyId);
       return claim;
    }

    public List<Claim> getClaimsByPolicy(String policyId) {
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(policyId, "Policy ID cannot be null or empty");
        return claimsByPolicy.getOrDefault(policyId, new ArrayList<>());
    }

    public String checkClaimStatus(String policyId) {
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(policyId, "Policy ID cannot be null or empty");

        if (claimsByPolicy.containsKey(policyId)) {
            LoggingUtil.logInfo("Claim status checked for policy ID: " + policyId);
            return "Claim status for policy ID " + policyId + ": " + claimsByPolicy.get(policyId);
        } else {
            LoggingUtil.logWarning("No claim found for policy ID: " + policyId);
            return "No claim found for policy ID: " + policyId;
        }
    }
}