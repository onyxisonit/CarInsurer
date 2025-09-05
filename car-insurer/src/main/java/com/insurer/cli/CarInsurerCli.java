package com.insurer.cli;

import org.springframework.context.ApplicationContext;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;

import com.insurer.CarInsurerApplication;
import com.insurer.operations.ClaimService;
import com.insurer.operations.PaymentService;
import com.insurer.operations.PolicyService;
import com.insurer.operations.QuoteService;

public class CarInsurerCli {

    public static void main(String[] args) {
        ApplicationContext ctx = new SpringApplicationBuilder(CarInsurerApplication.class)
            .web(WebApplicationType.NONE)
            .run(args);

        QuoteService quoteService = ctx.getBean(QuoteService.class);
        PolicyService policyService = ctx.getBean(PolicyService.class);
        PaymentService paymentService = ctx.getBean(PaymentService.class);
        ClaimService claimService = ctx.getBean(ClaimService.class);
    }
    
}
