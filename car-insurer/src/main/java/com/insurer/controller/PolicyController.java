package com.insurer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.insurer.operations.PolicyService;
import com.insurer.dto.IssuePolicyRequest;
import com.insurer.entities.Customer;
import com.insurer.entities.Policy;


@RestController
@RequestMapping("/api/policies")
public class PolicyController {
    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping("/issue")
    public ResponseEntity<Policy> issuePolicy(@Valid @RequestBody IssuePolicyRequest req) {
        Customer customer = new Customer(req.customerId(), "Test User", "test@email.com"); 
        Policy policy = policyService.issuePolicy(customer, req.coverageDetails(), req.premiumAmount()); // Assuming this method exists
        return ResponseEntity.status(HttpStatus.CREATED).body(policy);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Policy> getPolicy(@PathVariable String id) {
        Policy policy = policyService.getPolicy(id);
        if (policy == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(policy);
    }

    @GetMapping("/all")
    public ResponseEntity< Map<String, Policy>> getAllPolicies() {
        return ResponseEntity.ok(policyService.getAllPolicies());
    }
    
}
