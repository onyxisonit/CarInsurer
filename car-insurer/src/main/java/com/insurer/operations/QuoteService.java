package com.insurer.operations;

import com.insurer.entities.Customer;
import com.insurer.entities.Policy;
import com.insurer.utils.LoggingUtil;
import com.insurer.utils.DefensiveProgrammingUtil;

import java.util.HashMap;
import java.util.Map;

public class QuoteService {

    private Map<String, Policy> quotes = new HashMap<>();

    public Policy generateQuote(Customer customer, String coverageDetails, double premiumAmount) {
        DefensiveProgrammingUtil.validateCustomer(customer);
        Policy quote = new Policy();
        quote.setCustomerId(customer.getId());
        quote.setCoverageDetails(coverageDetails);
        quote.setPremiumAmount(premiumAmount);
        
        quotes.put(quote.getPolicyId(), quote);
        LoggingUtil.logQuoteGenerated(customer.getId(), quote);
        
        return quote;
    }

    public Policy getQuote(String policyId) {
        return quotes.get(policyId);
    }
}