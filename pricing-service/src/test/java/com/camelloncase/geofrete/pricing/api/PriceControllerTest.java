package com.camelloncase.geofrete.pricing.api;

import com.camelloncase.geofrete.pricing.core.PricingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PriceController.class)
class PriceControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    PricingService pricingService;

    @Test
    void getPrice_shouldReturnTotal() throws Exception {
        when(pricingService.calculateTotal(10.0, 2.0)).thenReturn(new BigDecimal("23.90"));

        mockMvc.perform(get("/price")
                        .param("distanceKm", "10.0")
                        .param("weightKg", "2.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total").value(23.90))
                .andExpect(jsonPath("$.currency").value("BRL"));
    }
}
