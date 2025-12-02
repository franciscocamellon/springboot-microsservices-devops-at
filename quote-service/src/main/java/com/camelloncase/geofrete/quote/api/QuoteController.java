package com.camelloncase.geofrete.quote.api;

import com.camelloncase.geofrete.quote.core.QuoteService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class QuoteController {

    private final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @PostMapping("/quotes")
    public QuoteResponse create(@RequestBody @Valid QuoteRequest request) {
        return quoteService.createQuote(request);
    }

    @GetMapping("/quotes/{id}")
    public QuoteResponse get(@PathVariable UUID id) {
        return quoteService.getQuote(id);
    }
}
