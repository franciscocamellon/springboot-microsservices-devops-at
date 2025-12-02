package com.camelloncase.geofrete.quote.core;

import com.camelloncase.geofrete.quote.api.QuoteRequest;
import com.camelloncase.geofrete.quote.api.QuoteResponse;
import com.camelloncase.geofrete.quote.clients.DistanceClient;
import com.camelloncase.geofrete.quote.clients.PricingClient;
import com.camelloncase.geofrete.quote.persistence.Quote;
import com.camelloncase.geofrete.quote.persistence.QuoteRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Service
public class QuoteService {

    private final QuoteRepository quoteRepository;
    private final DistanceClient distanceClient;
    private final PricingClient pricingClient;

    public QuoteService(QuoteRepository quoteRepository, DistanceClient distanceClient, PricingClient pricingClient) {
        this.quoteRepository = quoteRepository;
        this.distanceClient = distanceClient;
        this.pricingClient = pricingClient;
    }

    public QuoteResponse createQuote(QuoteRequest request) {
        double distanceKm = distanceClient.distanceKm(request.destLat(), request.destLon());
        BigDecimal total = pricingClient.price(distanceKm, request.weightKg());

        UUID id = UUID.randomUUID();
        Instant now = Instant.now();

        Quote quote = new Quote(
                id,
                request.destLat(),
                request.destLon(),
                request.weightKg(),
                distanceKm,
                total,
                "BRL",
                now
        );

        quoteRepository.save(quote);

        return new QuoteResponse(id, distanceKm, total, "BRL", now);
    }

    public QuoteResponse getQuote(UUID id) {
        Quote quote = quoteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cotação não encontrada: " + id));

        return new QuoteResponse(
                quote.getId(),
                quote.getDistanceKm(),
                quote.getTotal(),
                quote.getCurrency(),
                quote.getCreatedAt()
        );
    }
}
