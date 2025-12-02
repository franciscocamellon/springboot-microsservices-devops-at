package com.camelloncase.geofrete.quote.clients;

import java.math.BigDecimal;

public interface PricingClient {
    BigDecimal price(double distanceKm, double weightKg);
}
