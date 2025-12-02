package com.camelloncase.geofrete.location.api;

import com.camelloncase.geofrete.location.core.DistanceService;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
public class DistanceController {

    private final DistanceService distanceService;

    public DistanceController(DistanceService distanceService) {
        this.distanceService = distanceService;
    }

    @GetMapping("/distance")
    public DistanceResponse getDistance(
            @RequestParam @NotNull Double destLat,
            @RequestParam @NotNull Double destLon
    ) {
        double km = distanceService.distanceFromWarehouseKm(destLat, destLon);
        return new DistanceResponse(km);
    }
}
