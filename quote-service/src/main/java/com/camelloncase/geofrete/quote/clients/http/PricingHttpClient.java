package com.camelloncase.geofrete.quote.clients.http;

import com.camelloncase.geofrete.quote.clients.PricingClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;

@Component
public class PricingHttpClient implements PricingClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public PricingHttpClient(RestTemplate restTemplate, @Value("${clients.pricing-base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    @Override
    public BigDecimal price(double distanceKm, double weightKg) {
        String uri = UriComponentsBuilder.fromUriString(baseUrl)
                .path("/price")
                .queryParam("distanceKm", distanceKm)
                .queryParam("weightKg", weightKg)
                .toUriString();

        PriceResponse response = restTemplate.getForObject(uri, PriceResponse.class);
        if (response == null) {
            throw new IllegalStateException("pricing-service retornou resposta nula");
        }
        return response.total();
    }

    public record PriceResponse(BigDecimal total, String currency) {}
}
