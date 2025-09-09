package com.insurer;

import static org.junit.Assert.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.insurer.controller.QuoteController;
import com.insurer.operations.PolicyService;

@SpringBootTest
public class CarInsurerApplicationTests {

    @Autowired
    private QuoteController quoteController;

    @Autowired
    private PolicyService policyService;

    @Test
    void contextLoads() {
        
    }

    @Test
    void quoteControllerLoads() {
        assertNotNull(quoteController);
    }

    @Test
    void policyServiceLoads() {
        assertNotNull(policyService);
    }
}
