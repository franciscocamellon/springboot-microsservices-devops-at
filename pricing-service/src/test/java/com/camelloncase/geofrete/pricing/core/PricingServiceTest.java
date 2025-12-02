package com.camelloncase.geofrete.pricing.core;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PricingServiceTest {

    @Test
    void calculateTotal_shouldApplyMinimum() {
        PricingService service = new PricingService(
                new BigDecimal("1.00"),
                new BigDecimal("0.10"),
                new BigDecimal("0.10"),
                new BigDecimal("10.00")
        );

        BigDecimal total = service.calculateTotal(1.0, 1.0);
        assertEquals(new BigDecimal("10.00"), total);
    }

    @Test
    void calculateTotal_shouldCalculateAndRound() {
        PricingService service = new PricingService(
                new BigDecimal("9.90"),
                new BigDecimal("1.20"),
                new BigDecimal("0.80"),
                new BigDecimal("0.00")
        );

        BigDecimal total = service.calculateTotal(10.0, 2.5); // 9.90 + 12 + 2.00 = 23.90
        assertEquals(new BigDecimal("23.90"), total);
    }
}
