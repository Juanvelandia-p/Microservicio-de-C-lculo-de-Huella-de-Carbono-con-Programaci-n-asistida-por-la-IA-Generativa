package com.swnt.carbon.domain.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.swnt.carbon.domain.exception.InvalidInputException;

class CarbonFootprintInputAndResultTest {

    @Test
    void shouldThrowWhenInputVehicleTypeIsNull() {
        assertThrows(InvalidInputException.class, () -> new CarbonFootprintInput(
                null,
                new CargoWeightTons(new BigDecimal("1")),
                new DistanceKm(new BigDecimal("1")),
                new EfficiencyFactor(new BigDecimal("1"))
        ));
    }

    @Test
    void shouldThrowWhenInputDistanceIsNull() {
        assertThrows(InvalidInputException.class, () -> new CarbonFootprintInput(
                VehicleType.ELECTRICO,
                new CargoWeightTons(new BigDecimal("1")),
                null,
                new EfficiencyFactor(new BigDecimal("1"))
        ));
    }

    @Test
    void shouldThrowWhenResultIsNegative() {
        assertThrows(InvalidInputException.class, () -> new CarbonFootprintResult(new BigDecimal("-1")));
    }

    @Test
    void shouldThrowWhenResultIsNull() {
        assertThrows(InvalidInputException.class, () -> new CarbonFootprintResult(null));
    }
}
