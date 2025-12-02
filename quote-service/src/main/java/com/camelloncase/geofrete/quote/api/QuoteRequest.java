package com.camelloncase.geofrete.quote.api;

import jakarta.validation.constraints.NotNull;

public record QuoteRequest(
        @NotNull Double destLat,
        @NotNull Double destLon,
        @NotNull Double weightKg
) {}
