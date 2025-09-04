package com.operations;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;

import java.math.BigDecimal;

import org.junit.Test;

import com.insurer.entities.CoverageType;
import com.insurer.entities.Customer;
import com.insurer.entities.Quote;
import com.insurer.operations.QuoteService;

public class QuoteServiceTest {
    @Test
    public void testGenerateQuoteSuccessful() {
        QuoteService qs = new QuoteService();
        Customer c = new Customer("cust", "John Doe", "john@email.com");
        Quote q = qs.generateQuote(c, "Basic coverage", BigDecimal.valueOf(15000), CoverageType.COMPREHENSIVE);

        assertNotNull(q);
        assertNotNull(q.getQuoteId());
        assertEquals("cust", q.getCustomerId());
        assertEquals("Basic coverage", q.getCoverageDetails());
        assertEquals(BigDecimal.valueOf(15000), q.getPremiumAmount());
        assertEquals(CoverageType.COMPREHENSIVE, q.getCoverageType());
        assertNotNull(q.getCreatedAt());
    }

    @Test
    public void testGenerateQuoteValidation() {
        QuoteService qs1 = new QuoteService();
        Customer c1 = new Customer("c1", "Jane Doe", "jane@email.com");

        //premium must be positive
        assertThrows(IllegalArgumentException.class, () -> {
            qs1.generateQuote(c1, "Premium Coverage", BigDecimal.valueOf(-1), CoverageType.COMPREHENSIVE);
        });

        //customer must not be null
        assertThrows(IllegalArgumentException.class, () -> {
            qs1.generateQuote(null, "Premium Coverage", BigDecimal.valueOf(1), CoverageType.LIABILITY);
        });

        //coverage details cannot be blank
        assertThrows(IllegalArgumentException.class, () -> {
            qs1.generateQuote(c1, " ", BigDecimal.valueOf(1), CoverageType.COMPREHENSIVE);
        });

        //coverage type cannot be null
        assertThrows(IllegalArgumentException.class, () -> {
            qs1.generateQuote(c1, "Premium Coverage", BigDecimal.valueOf(1), null);
        });
    }
}
