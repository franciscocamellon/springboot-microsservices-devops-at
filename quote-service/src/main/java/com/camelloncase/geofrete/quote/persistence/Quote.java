package com.camelloncase.geofrete.quote.persistence;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "quotes")
public class Quote {

    @Id
    private UUID id;

    private double destLat;
    private double destLon;
    private double weightKg;

    private double distanceKm;

    private BigDecimal total;
    private String currency;

    private Instant createdAt;

    protected Quote() {}

    public Quote(UUID id, double destLat, double destLon, double weightKg, double distanceKm, BigDecimal total, String currency, Instant createdAt) {
        this.id = id;
        this.destLat = destLat;
        this.destLon = destLon;
        this.weightKg = weightKg;
        this.distanceKm = distanceKm;
        this.total = total;
        this.currency = currency;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public double getDestLat() { return destLat; }
    public double getDestLon() { return destLon; }
    public double getWeightKg() { return weightKg; }
    public double getDistanceKm() { return distanceKm; }
    public BigDecimal getTotal() { return total; }
    public String getCurrency() { return currency; }
    public Instant getCreatedAt() { return createdAt; }
}
