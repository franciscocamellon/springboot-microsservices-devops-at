package com.camelloncase.geofrete.location.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DistanceServiceTest {

    @Test
    void haversineKm_shouldReturnZeroForSamePoint() {
        DistanceService service = new DistanceService(0, 0);
        assertEquals(0.0, service.haversineKm(10, 10, 10, 10), 1e-9);
    }

    @Test
    void haversineKm_shouldReturnExpectedApproxDistance() {
        // Brasília (aprox) x Goiânia (aprox) ~ 173 km (depende do ponto exato)
        DistanceService service = new DistanceService(0, 0);
        double km = service.haversineKm(-15.793889, -47.882778, -16.6864, -49.2643);
        assertTrue(km > 150 && km < 220, "Distância esperada em um intervalo razoável. Obtido: " + km);
    }

    @Test
    void distanceFromWarehouseKm_shouldUseWarehouseCoordinates() {
        DistanceService service = new DistanceService(1.0, 1.0);
        double km = service.distanceFromWarehouseKm(1.0, 2.0);
        assertTrue(km > 0);
    }
}
