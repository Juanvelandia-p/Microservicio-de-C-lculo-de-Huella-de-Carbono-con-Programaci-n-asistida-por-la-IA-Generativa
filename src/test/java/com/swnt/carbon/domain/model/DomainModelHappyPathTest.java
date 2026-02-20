package com.swnt.carbon.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class DomainModelHappyPathTest {

    @Test
    void shouldCreateValueObjectsWithBoundaryValidValues() {
        CargoWeightTons cargo = new CargoWeightTons(BigDecimal.ZERO);
        DistanceKm distance = new DistanceKm(new BigDecimal("10000000"));
        EfficiencyFactor efficiency = new EfficiencyFactor(new BigDecimal("100"));

        assertEquals(0, cargo.value().compareTo(BigDecimal.ZERO));
        assertEquals(0, distance.value().compareTo(new BigDecimal("10000000")));
        assertEquals(0, efficiency.value().compareTo(new BigDecimal("100")));
    }

    @Test
    void shouldComputeEfficiencyEmissionAdjustment() {
        EfficiencyFactor efficiency = new EfficiencyFactor(new BigDecimal("2"));

        assertEquals(0, efficiency.emissionAdjustment().compareTo(new BigDecimal("0.5")));
    }

    @Test
    void shouldCreateInputAndExposeStronglyTypedValues() {
        CarbonFootprintInput input = new CarbonFootprintInput(
                VehicleType.HIBRIDO,
                new CargoWeightTons(new BigDecimal("3.5")),
                new DistanceKm(new BigDecimal("120")),
                new EfficiencyFactor(new BigDecimal("1.25"))
        );

        assertEquals(VehicleType.HIBRIDO, input.vehicleType());
        assertEquals(0, input.cargoWeightTons().value().compareTo(new BigDecimal("3.5")));
        assertEquals(0, input.distanceKm().value().compareTo(new BigDecimal("120")));
        assertEquals(0, input.efficiencyFactor().value().compareTo(new BigDecimal("1.25")));
    }

    @Test
    void shouldCreateResultWithZeroAndPositiveValues() {
        CarbonFootprintResult zero = new CarbonFootprintResult(BigDecimal.ZERO);
        CarbonFootprintResult positive = new CarbonFootprintResult(new BigDecimal("25.123456"));

        assertEquals(0, zero.totalKgCo2e().compareTo(BigDecimal.ZERO));
        assertEquals(0, positive.totalKgCo2e().compareTo(new BigDecimal("25.123456")));
    }
}
