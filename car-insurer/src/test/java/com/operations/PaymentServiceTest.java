package com.operations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;

import java.math.BigDecimal;
import java.util.List;

import org.junit.Test;

import com.insurer.entities.CoverageType;
import com.insurer.entities.Customer;
import com.insurer.entities.Payment;
import com.insurer.entities.Policy;
import com.insurer.operations.PaymentService;
import com.insurer.operations.PolicyService;

public class PaymentServiceTest {
    @Test
    public void makePaymentSuccessful() {
        PolicyService ps = new PolicyService();
        Customer c = new Customer("c", "Jake", "jakob@email.com");
        Policy policy = ps.issuePolicy(c, "Full Coverage", BigDecimal.valueOf(100), CoverageType.PERSONAL_INJURY_PROTECTION);

        PaymentService pays = new PaymentService(ps);
        Payment payment = pays.makePayment(policy.getPolicyId(), BigDecimal.valueOf(1000));

        assertNotNull(payment);
        assertEquals(policy.getPolicyId(), payment.getPolicyId());
        assertEquals(BigDecimal.valueOf(1000), payment.getAmount());
        assertNotNull(payment.getPaymentDate());

        List<Payment> history = pays.getPaymentHistory();
        assertEquals(1, history.size());
    }

    @Test
    public void testMakePaymentUnknownPolicy() {
        PaymentService pays1 = new PaymentService(new PolicyService());
        assertThrows(IllegalArgumentException.class, () -> {
            pays1.makePayment("ghost", BigDecimal.valueOf(50));
        });
    }

    @Test
    public void testIssuePaymentAmountNegValidation() {
        PolicyService ps1 = new PolicyService();
        PaymentService pays2 = new PaymentService(ps1);

        Customer c1 = new Customer("c1", "Bob", "bobs@gmail.com");
        Policy policy1 = ps1.issuePolicy(c1, "Full", BigDecimal.valueOf(100), CoverageType.UNINSURED_MOTORIST);

        //payment must be positive
        assertThrows(IllegalArgumentException.class, () -> {
           pays2.makePayment(policy1.getPolicyId(), BigDecimal.valueOf(-1));
        });
    }
    
}
