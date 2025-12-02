package com.camelloncase.geofrete.quote.clients.http;

import com.camelloncase.geofrete.quote.clients.DistanceClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class LocationHttpClient implements DistanceClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public LocationHttpClient(RestTemplate restTemplate, @Value("${clients.location-base-url}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    @Override
    public double distanceKm(double destLat, double destLon) {
        String uri = UriComponentsBuilder.fromUriString(baseUrl)
                .path("/distance")
                .queryParam("destLat", destLat)
                .queryParam("destLon", destLon)
                .toUriString();

        DistanceResponse response = restTemplate.getForObject(uri, DistanceResponse.class);
        if (response == null) {
            throw new IllegalStateException("location-service retornou resposta nula");
        }
        return response.distanceKm();
    }

    public record DistanceResponse(double distanceKm) {}
}
