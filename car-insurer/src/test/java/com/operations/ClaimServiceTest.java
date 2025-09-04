package com.operations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Test;

import com.insurer.entities.Claim;
import com.insurer.entities.ClaimStatus;
import com.insurer.operations.ClaimService;

public class ClaimServiceTest {
    @Test
    public void claimCreatedandRetrivedSuccessfully() {
        ClaimService cs = new ClaimService();
        Claim c = cs.submitClaim("policy123", "Rear bumper damage");

        assertNotNull(c);
        assertEquals("policy123", c.getPolicyId());
        assertNotNull(c.getClaimId());
        assertEquals(ClaimStatus.FILED, c.getStatus());
        assertNotNull(c.getCreatedAt());

        List<Claim> claims = cs.getClaimsByPolicy("policy123");
        assertEquals(1, claims.size());
    }

    @Test
    public void testGetClaimsEmptyforUnknownPolicy() {
        ClaimService cs1 = new ClaimService();
        List<Claim> claims = cs1.getClaimsByPolicy("ghost");
        assertNotNull(claims);
        assertTrue(claims.isEmpty());
    }

    @Test
    public void testSubmitClaimValidation() {
        ClaimService cs2 = new ClaimService();

        assertThrows(IllegalArgumentException.class, () -> {
            cs2.submitClaim(" ", "desc");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            cs2.submitClaim("p1", " ");
        });
    }
}
