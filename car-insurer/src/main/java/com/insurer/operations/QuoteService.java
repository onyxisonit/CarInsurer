package com.insurer.operations;

import com.insurer.entities.Customer;
import com.insurer.entities.CoverageType;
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

    public Quote generateQuote(Customer customer, String coverageDetails, BigDecimal premiumAmount, CoverageType coverageType) {
        DefensiveProgrammingUtil.validateCustomer(customer);
        DefensiveProgrammingUtil.validateStringNotNullOrEmpty(coverageDetails, "Coverage details cannot be null or empty");
        DefensiveProgrammingUtil.validatePositiveNumber(premiumAmount, "Premium amount must be positive");
        DefensiveProgrammingUtil.validateNotNull(coverageType, "Insurance type cannot be null");
      
        Quote quote = new Quote();
        quote.setQuoteId(UUID.randomUUID().toString());
        quote.setCustomerId(customer.getId());
        quote.setCoverageDetails(coverageDetails);
        quote.setPremiumAmount(premiumAmount);
        quote.setCreatedAt(LocalDateTime.now());
        quote.setCoverageType(coverageType);
    
        quotes.put(quote.getQuoteId(), quote);
        LoggingUtil.logQuoteGenerated(customer.getId(), quote);
        
        return quote;
    }

    public Quote getQuote(String quoteId) {
        return quotes.get(quoteId);
    }
}