package com.camelloncase.geofrete.quote.core;

import com.camelloncase.geofrete.quote.api.QuoteRequest;
import com.camelloncase.geofrete.quote.api.QuoteResponse;
import com.camelloncase.geofrete.quote.clients.DistanceClient;
import com.camelloncase.geofrete.quote.clients.PricingClient;
import com.camelloncase.geofrete.quote.persistence.Quote;
import com.camelloncase.geofrete.quote.persistence.QuoteRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class QuoteServiceTest {

    @Test
    void createQuote_shouldCallClientsAndPersist() {
        QuoteRepository repo = mock(QuoteRepository.class);
        DistanceClient distanceClient = mock(DistanceClient.class);
        PricingClient pricingClient = mock(PricingClient.class);

        when(distanceClient.distanceKm(-15.8, -47.88)).thenReturn(12.34);
        when(pricingClient.price(12.34, 3.2)).thenReturn(new BigDecimal("27.90"));

        QuoteService service = new QuoteService(repo, distanceClient, pricingClient);

        QuoteResponse response = service.createQuote(new QuoteRequest(-15.8, -47.88, 3.2));

        assertNotNull(response.quoteId());
        assertEquals(12.34, response.distanceKm(), 1e-9);
        assertEquals(new BigDecimal("27.90"), response.total());
        assertEquals("BRL", response.currency());
        assertNotNull(response.createdAt());

        verify(distanceClient).distanceKm(-15.8, -47.88);
        verify(pricingClient).price(12.34, 3.2);

        ArgumentCaptor<Quote> captor = ArgumentCaptor.forClass(Quote.class);
        verify(repo).save(captor.capture());
        assertEquals(response.quoteId(), captor.getValue().getId());
    }

    @Test
    void getQuote_shouldReturnMappedResponse() {
        QuoteRepository repo = mock(QuoteRepository.class);
        DistanceClient distanceClient = mock(DistanceClient.class);
        PricingClient pricingClient = mock(PricingClient.class);

        UUID id = UUID.randomUUID();
        Quote quote = new Quote(
                id, -1, -2, 3, 4.5,
                new BigDecimal("19.90"), "BRL",
                java.time.Instant.parse("2025-12-01T00:00:00Z")
        );

        when(repo.findById(id)).thenReturn(Optional.of(quote));

        QuoteService service = new QuoteService(repo, distanceClient, pricingClient);
        QuoteResponse response = service.getQuote(id);

        assertEquals(id, response.quoteId());
        assertEquals(4.5, response.distanceKm(), 1e-9);
        assertEquals(new BigDecimal("19.90"), response.total());
    }

    @Test
    void getQuote_shouldThrowWhenNotFound() {
        QuoteRepository repo = mock(QuoteRepository.class);
        QuoteService service = new QuoteService(repo, mock(DistanceClient.class), mock(PricingClient.class));

        UUID id = UUID.randomUUID();
        when(repo.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> service.getQuote(id));
    }
}
