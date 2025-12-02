package com.camelloncase.geofrete.location.core;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DistanceService {

    private final double warehouseLat;
    private final double warehouseLon;

    public DistanceService(
            @Value("${warehouse.lat:-15.7942}") double warehouseLat,
            @Value("${warehouse.lon:-47.8822}") double warehouseLon
    ) {
        this.warehouseLat = warehouseLat;
        this.warehouseLon = warehouseLon;
    }

    public double distanceFromWarehouseKm(double destLat, double destLon) {
        return haversineKm(warehouseLat, warehouseLon, destLat, destLon);
    }

    // Haversine formula — retorna distância em KM
    public double haversineKm(double lat1, double lon1, double lat2, double lon2) {
        final double R = 6371.0; // Raio médio da Terra em km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}
