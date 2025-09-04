package com.insurer.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.insurer.dto.GenerateQuoteRequest;
import com.insurer.entities.Customer;
import com.insurer.entities.Quote;
import com.insurer.operations.QuoteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/quotes")
public class QuoteController {
    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping("/generate")
    public ResponseEntity<Quote> generateQuote(@Valid @RequestBody GenerateQuoteRequest req) {
        Customer customer = new Customer(req.customerId(), "Test User", "test@email.com");
        Quote quote = quoteService.generateQuote(customer, req.coverageDetails(), req.premiumAmount(), req.coverageType());
        return ResponseEntity.status(HttpStatus.CREATED).body(quote);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Quote> getQuote(@PathVariable String id) {
        Quote quote = quoteService.getQuote(id);
        if (quote == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(quote);
    }

}
