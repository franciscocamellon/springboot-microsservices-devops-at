package com.camelloncase.geofrete.pricing.api;

import com.camelloncase.geofrete.pricing.core.PricingService;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@Validated
@RestController
public class PriceController {

    private final PricingService pricingService;

    public PriceController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @GetMapping("/price")
    public PriceResponse getPrice(
            @RequestParam @NotNull @PositiveOrZero Double distanceKm,
            @RequestParam @NotNull @PositiveOrZero Double weightKg
    ) {
        BigDecimal total = pricingService.calculateTotal(distanceKm, weightKg);
        return new PriceResponse(total, "BRL");
    }
}
