package com.swnt.carbon.domain.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.swnt.carbon.domain.exception.InvalidInputException;

class DomainValueObjectsValidationTest {

    @Test
    void shouldThrowWhenCargoWeightIsNegative() {
        assertThrows(InvalidInputException.class, () -> new CargoWeightTons(new BigDecimal("-0.01")));
    }

    @Test
    void shouldThrowWhenEfficiencyFactorIsZero() {
        assertThrows(InvalidInputException.class, () -> new EfficiencyFactor(BigDecimal.ZERO));
    }

    @Test
    void shouldThrowWhenDistanceExceedsMaximumLimit() {
        assertThrows(InvalidInputException.class, () -> new DistanceKm(new BigDecimal("10000000.000001")));
    }

    @Test
    void shouldThrowWhenCargoWeightExceedsMaximumLimit() {
        assertThrows(InvalidInputException.class, () -> new CargoWeightTons(new BigDecimal("100000.000001")));
    }

    @Test
    void shouldThrowWhenEfficiencyFactorExceedsMaximumLimit() {
        assertThrows(InvalidInputException.class, () -> new EfficiencyFactor(new BigDecimal("100.000001")));
    }
}
