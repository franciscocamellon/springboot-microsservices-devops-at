package com.camelloncase.geofrete.pricing.api;

import java.math.BigDecimal;

public record PriceResponse(BigDecimal total, String currency) {}
