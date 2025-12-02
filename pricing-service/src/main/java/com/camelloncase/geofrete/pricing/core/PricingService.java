package com.camelloncase.geofrete.pricing.core;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PricingService {

    private final BigDecimal baseFee;
    private final BigDecimal perKm;
    private final BigDecimal perKg;
    private final BigDecimal minTotal;

    public PricingService(
            @Value("${pricing.base-fee:9.90}") BigDecimal baseFee,
            @Value("${pricing.per-km:1.20}") BigDecimal perKm,
            @Value("${pricing.per-kg:0.80}") BigDecimal perKg,
            @Value("${pricing.min-total:19.90}") BigDecimal minTotal
    ) {
        this.baseFee = baseFee;
        this.perKm = perKm;
        this.perKg = perKg;
        this.minTotal = minTotal;
    }

    public BigDecimal calculateTotal(double distanceKm, double weightKg) {
        BigDecimal km = BigDecimal.valueOf(distanceKm);
        BigDecimal kg = BigDecimal.valueOf(weightKg);

        BigDecimal total = baseFee
                .add(perKm.multiply(km))
                .add(perKg.multiply(kg));

        if (total.compareTo(minTotal) < 0) {
            total = minTotal;
        }

        return total.setScale(2, RoundingMode.HALF_UP);
    }
}
