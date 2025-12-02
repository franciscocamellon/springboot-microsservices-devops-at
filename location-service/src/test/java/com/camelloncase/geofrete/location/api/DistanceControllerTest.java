package com.camelloncase.geofrete.location.api;

import com.camelloncase.geofrete.location.core.DistanceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DistanceController.class)
class DistanceControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    DistanceService distanceService;

    @Test
    void getDistance_shouldReturnDistanceKm() throws Exception {
        when(distanceService.distanceFromWarehouseKm(-15.8, -47.88)).thenReturn(12.34);

        mockMvc.perform(get("/distance")
                        .param("destLat", "-15.8")
                        .param("destLon", "-47.88"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.distanceKm").value(12.34));
    }
}
