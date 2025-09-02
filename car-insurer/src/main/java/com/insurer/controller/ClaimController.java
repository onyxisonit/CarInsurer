package com.insurer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insurer.dto.SubmitClaimRequest;
import com.insurer.entities.Claim;
import com.insurer.operations.ClaimService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {
    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    @PostMapping("/submit")
    public ResponseEntity<Claim> submitClaim(@Valid @RequestBody SubmitClaimRequest req) {
        Claim claim = claimService.submitClaim(req.policyId(), req.description());
        return ResponseEntity.status(HttpStatus.CREATED).body(claim);
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<Claim>> getClaim(@PathVariable String id) {
        List<Claim> claim = claimService.getClaimsByPolicy(id);
        if (claim == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(claim);
    }
}
