package com.operations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;

import java.math.BigDecimal;

import org.junit.Test;

import com.insurer.entities.CoverageType;
import com.insurer.entities.Customer;
import com.insurer.entities.Policy;
import com.insurer.operations.PolicyService;

public class PolicyServiceTest {
    @Test
    public void testIssuePolicySuccessful() {
        PolicyService ps = new PolicyService();
        Customer c = new Customer("c505", "Jesse", "jesse@email.com");
        Policy p = ps.issuePolicy(c, "Full Coverage", BigDecimal.valueOf(10009.99), CoverageType.PERSONAL_INJURY_PROTECTION);

        assertNotNull(p);
        assertNotNull(p.getPolicyId());
        assertEquals("c505", p.getCustomerId());
        assertEquals("Full Coverage", p.getCoverageDetails());
        assertEquals(BigDecimal.valueOf(10009.99), p.getPremiumAmount());
        assertNotNull(ps.getPolicy(p.getPolicyId()));
    }

    @Test
    public void testGetPolicyNotFound() {
        PolicyService ps1 = new PolicyService();
        assertNull(ps1.getPolicy("Does Not Exist"));
    }

    @Test
    public void testIssuePolicyValidation() {
        PolicyService ps2 = new PolicyService();
        Customer c1 = new Customer("c3", "Cece", "cecesees@gmail.com");

        //premium must be positive
        assertThrows(IllegalArgumentException.class, () -> {
            ps2.issuePolicy(c1, "Premium Coverage", BigDecimal.valueOf(-1), CoverageType.COMPREHENSIVE);
        });

        //customer must not be null
        assertThrows(IllegalArgumentException.class, () -> {
            ps2.issuePolicy(null, "Premium Coverage", BigDecimal.valueOf(1), CoverageType.LIABILITY);
        });

        //coverage details cannot be blank
        assertThrows(IllegalArgumentException.class, () -> {
            ps2.issuePolicy(c1, " ", BigDecimal.valueOf(1), CoverageType.COMPREHENSIVE);
        });

        //coverage type cannot be null
        assertThrows(IllegalArgumentException.class, () -> {
            ps2.issuePolicy(c1, "Premium Coverage", BigDecimal.valueOf(1), null);
        });
    }
}
