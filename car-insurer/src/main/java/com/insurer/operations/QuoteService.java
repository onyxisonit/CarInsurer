package com.insurer.operations;

import com.insurer.entities.Customer;
import com.insurer.entities.Quote;
import com.insurer.utils.LoggingUtil;
import com.insurer.utils.DefensiveProgrammingUtil;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class QuoteService {

    private Map<String, Quote> quotes = new HashMap<>();

    public Quote generateQuote(Customer customer, String coverageDetails, BigDecimal premiumAmount) {
        DefensiveProgrammingUtil.validateCustomer(customer);

        Quote quote = new Quote();
        quote.setQuoteId(UUID.randomUUID().toString());
        quote.setCustomerId(customer.getId());
        quote.setCoverageDetails(coverageDetails);
        quote.setPremiumAmount(premiumAmount);
        quote.setCreatedAt(LocalDateTime.now());
    
        quotes.put(quote.getQuoteId(), quote);
        LoggingUtil.logQuoteGenerated(customer.getId(), quote);
        
        return quote;
    }

    public Quote getQuote(String quoteId) {
        return quotes.get(quoteId);
    }
}