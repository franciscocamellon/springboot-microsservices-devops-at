package com.camelloncase.geofrete.quote.clients.http;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LocationHttpClientTest {

	@Test
	void distanceKm_shouldBuildCorrectUri_andReturnDistance() {
		RestTemplate restTemplate = mock(RestTemplate.class);
		String baseUrl = "http://location-service:8080";

		LocationHttpClient client = new LocationHttpClient(restTemplate, baseUrl);

		// given
		double destLat = -15.8;
		double destLon = -47.88;

		when(restTemplate.getForObject(anyString(), eq(LocationHttpClient.DistanceResponse.class)))
				.thenReturn(new LocationHttpClient.DistanceResponse(12.34));

		// when
		double result = client.distanceKm(destLat, destLon);

		// then
		assertEquals(12.34, result, 1e-9);

		ArgumentCaptor<String> urlCaptor = ArgumentCaptor.forClass(String.class);
		verify(restTemplate).getForObject(urlCaptor.capture(), eq(LocationHttpClient.DistanceResponse.class));

		String calledUrl = urlCaptor.getValue();
		assertTrue(calledUrl.startsWith(baseUrl + "/distance?"), "URL deve começar com /distance");
		assertTrue(calledUrl.contains("destLat=-15.8"), "URL deve conter destLat");
		assertTrue(calledUrl.contains("destLon=-47.88"), "URL deve conter destLon");
	}

	@Test
	void distanceKm_shouldThrowWhenResponseIsNull() {
		RestTemplate restTemplate = mock(RestTemplate.class);
		LocationHttpClient client = new LocationHttpClient(restTemplate, "http://location-service:8080");

		when(restTemplate.getForObject(anyString(), eq(LocationHttpClient.DistanceResponse.class)))
				.thenReturn(null);

		IllegalStateException ex = assertThrows(IllegalStateException.class,
				() -> client.distanceKm(-15.8, -47.88));

		assertEquals("location-service retornou resposta nula", ex.getMessage());
	}
}
