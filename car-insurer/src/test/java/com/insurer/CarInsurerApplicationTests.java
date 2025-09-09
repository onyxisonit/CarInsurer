package com.insurer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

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
        assertThat(quoteController).isNotNull();
    }

    @Test
    void policyServiceLoads() {
        assertThat(policyService).isNotNull();
    }
}
