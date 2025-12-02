package com.camelloncase.geofrete.quote.api;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record QuoteResponse(
        UUID quoteId,
        double distanceKm,
        BigDecimal total,
        String currency,
        Instant createdAt
) {}
