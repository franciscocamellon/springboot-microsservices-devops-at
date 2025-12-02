package com.camelloncase.geofrete.quote.api;

import com.camelloncase.geofrete.quote.core.QuoteService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(QuoteController.class)
class QuoteControllerTest {

	private final ObjectMapper objectMapper = new ObjectMapper();

	@Autowired
	MockMvc mockMvc;

    @MockitoBean
    QuoteService quoteService;

    @Test
    void create_shouldReturnQuoteResponse() throws Exception {
        UUID id = UUID.randomUUID();
        Instant now = Instant.parse("2025-12-01T00:00:00Z");

        QuoteResponse resp = new QuoteResponse(id, 12.34, new BigDecimal("27.90"), "BRL", now);
        when(quoteService.createQuote(new QuoteRequest(-15.8, -47.88, 3.2))).thenReturn(resp);

        mockMvc.perform(post("/quotes")
                        .contentType("application/json")
                        .content(objectMapper.writeValueAsString(new QuoteRequest(-15.8, -47.88, 3.2))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quoteId").value(id.toString()))
                .andExpect(jsonPath("$.distanceKm").value(12.34))
                .andExpect(jsonPath("$.total").value(27.90))
                .andExpect(jsonPath("$.currency").value("BRL"))
                .andExpect(jsonPath("$.createdAt").value(now.toString()));
    }

    @Test
    void get_shouldReturnQuoteResponse() throws Exception {
        UUID id = UUID.randomUUID();
        Instant now = Instant.parse("2025-12-01T00:00:00Z");

        QuoteResponse resp = new QuoteResponse(id, 1.0, new BigDecimal("19.90"), "BRL", now);
        when(quoteService.getQuote(id)).thenReturn(resp);

        mockMvc.perform(get("/quotes/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.quoteId").value(id.toString()))
                .andExpect(jsonPath("$.total").value(19.90));
    }
}
