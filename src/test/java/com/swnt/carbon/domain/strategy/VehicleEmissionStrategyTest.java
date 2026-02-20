package com.swnt.carbon.domain.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.swnt.carbon.domain.exception.InvalidInputException;
import com.swnt.carbon.domain.model.CargoWeightTons;
import com.swnt.carbon.domain.model.DistanceKm;
import com.swnt.carbon.domain.model.EfficiencyFactor;
import com.swnt.carbon.domain.model.VehicleType;

class VehicleEmissionStrategyTest {

    @Test
    void shouldThrowWhenDistanceIsNull() {
        VehicleEmissionStrategy strategy = new ElectricVehicleEmissionStrategy();

        assertThrows(InvalidInputException.class, () -> strategy.calculateTotalEmission(
                null,
                new CargoWeightTons(new BigDecimal("1")),
                new EfficiencyFactor(new BigDecimal("1"))
        ));
    }

    @Test
    void shouldThrowWhenCargoWeightIsNull() {
        VehicleEmissionStrategy strategy = new ElectricVehicleEmissionStrategy();

        assertThrows(InvalidInputException.class, () -> strategy.calculateTotalEmission(
                new DistanceKm(new BigDecimal("10")),
                null,
                new EfficiencyFactor(new BigDecimal("1"))
        ));
    }

    @Test
    void shouldThrowWhenEfficiencyFactorIsNull() {
        VehicleEmissionStrategy strategy = new ElectricVehicleEmissionStrategy();

        assertThrows(InvalidInputException.class, () -> strategy.calculateTotalEmission(
                new DistanceKm(new BigDecimal("10")),
                new CargoWeightTons(new BigDecimal("2")),
                null
        ));
    }

    @Test
    void shouldThrowWhenFactorsAreNegativeInStrategyConfiguration() {
        VehicleEmissionStrategy invalidStrategy = new VehicleEmissionStrategy() {
            @Override
            public VehicleType supportedType() {
                return VehicleType.ELECTRICO;
            }

            @Override
            public BigDecimal baseEmissionFactorKgCo2ePerKm() {
                return new BigDecimal("-0.1");
            }

            @Override
            public BigDecimal cargoEmissionFactorKgCo2ePerKmPerTon() {
                return BigDecimal.ZERO;
            }
        };

        assertThrows(InvalidInputException.class, () -> invalidStrategy.calculateTotalEmission(
                new DistanceKm(new BigDecimal("10")),
                new CargoWeightTons(new BigDecimal("1")),
                new EfficiencyFactor(new BigDecimal("1"))
        ));
    }

    @Test
    void shouldCalculateFromDefaultMethodUsingConcreteFactors() {
        VehicleEmissionStrategy strategy = new HybridVehicleEmissionStrategy();

        BigDecimal total = strategy.calculateTotalEmission(
                new DistanceKm(new BigDecimal("50")),
                new CargoWeightTons(new BigDecimal("3")),
                new EfficiencyFactor(new BigDecimal("2"))
        );

        assertEquals(0, total.compareTo(new BigDecimal("4.500")));
    }
}
