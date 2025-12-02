package com.camelloncase.geofrete.quote.clients.http;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PricingHttpClientTest {

	@Test
	void price_shouldBuildCorrectUri_andReturnTotal() {
		RestTemplate restTemplate = mock(RestTemplate.class);
		String baseUrl = "http://pricing-service:8080";

		PricingHttpClient client = new PricingHttpClient(restTemplate, baseUrl);

		double distanceKm = 12.34;
		double weightKg = 3.2;

		when(restTemplate.getForObject(anyString(), eq(PricingHttpClient.PriceResponse.class)))
				.thenReturn(new PricingHttpClient.PriceResponse(new BigDecimal("27.90"), "BRL"));

		BigDecimal result = client.price(distanceKm, weightKg);

		assertEquals(new BigDecimal("27.90"), result);

		ArgumentCaptor<String> urlCaptor = ArgumentCaptor.forClass(String.class);
		verify(restTemplate).getForObject(urlCaptor.capture(), eq(PricingHttpClient.PriceResponse.class));

		String calledUrl = urlCaptor.getValue();
		assertTrue(calledUrl.startsWith(baseUrl + "/price?"), "URL deve começar com /price");

		// Pode variar a quantidade de casas decimais dependendo do double -> string
		assertTrue(calledUrl.contains("distanceKm="), "URL deve conter distanceKm");
		assertTrue(calledUrl.contains("weightKg="), "URL deve conter weightKg");
		assertTrue(calledUrl.contains("distanceKm=12.34") || calledUrl.contains("distanceKm=12.340"),
				"URL deve conter o valor de distanceKm");
		assertTrue(calledUrl.contains("weightKg=3.2") || calledUrl.contains("weightKg=3.20"),
				"URL deve conter o valor de weightKg");
	}

	@Test
	void price_shouldThrowWhenResponseIsNull() {
		RestTemplate restTemplate = mock(RestTemplate.class);
		PricingHttpClient client = new PricingHttpClient(restTemplate, "http://pricing-service:8080");

		when(restTemplate.getForObject(anyString(), eq(PricingHttpClient.PriceResponse.class)))
				.thenReturn(null);

		IllegalStateException ex = assertThrows(IllegalStateException.class,
				() -> client.price(12.34, 3.2));

		assertEquals("pricing-service retornou resposta nula", ex.getMessage());
	}
}