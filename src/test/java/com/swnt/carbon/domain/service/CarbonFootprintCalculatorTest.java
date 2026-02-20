package com.swnt.carbon.domain.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

import com.swnt.carbon.domain.exception.UnsupportedVehicleTypeException;
import com.swnt.carbon.domain.model.CarbonFootprintInput;
import com.swnt.carbon.domain.model.CarbonFootprintResult;
import com.swnt.carbon.domain.model.CargoWeightTons;
import com.swnt.carbon.domain.model.DistanceKm;
import com.swnt.carbon.domain.model.EfficiencyFactor;
import com.swnt.carbon.domain.model.VehicleType;
import com.swnt.carbon.domain.strategy.DieselVehicleEmissionStrategy;
import com.swnt.carbon.domain.strategy.ElectricVehicleEmissionStrategy;
import com.swnt.carbon.domain.strategy.HybridVehicleEmissionStrategy;

class CarbonFootprintCalculatorTest {

    private static CarbonFootprintCalculator defaultCalculator() {
        VehicleEmissionStrategyResolver resolver = new InMemoryVehicleEmissionStrategyResolver(List.of(
                new ElectricVehicleEmissionStrategy(),
                new DieselVehicleEmissionStrategy(),
                new HybridVehicleEmissionStrategy()
        ));
        return new CarbonFootprintCalculator(resolver);
    }

    @ParameterizedTest
    @CsvSource({
            "ELECTRICO,3.500000",
            "DIESEL,12.000000",
            "HIBRIDO,8.000000"
    })
    void shouldCalculateExpectedEmissionByVehicleType(VehicleType vehicleType, String expectedTotal) {
        CarbonFootprintCalculator calculator = defaultCalculator();

        CarbonFootprintInput input = new CarbonFootprintInput(
                vehicleType,
                new CargoWeightTons(new BigDecimal("2")),
                new DistanceKm(new BigDecimal("100")),
                new EfficiencyFactor(new BigDecimal("2"))
        );

        CarbonFootprintResult result = calculator.calculate(input);

        assertEquals(0, result.totalKgCo2e().compareTo(new BigDecimal(expectedTotal)));
    }

    @Test
    void shouldReturnZeroWhenDistanceIsZero() {
        CarbonFootprintCalculator calculator = defaultCalculator();

        CarbonFootprintInput input = new CarbonFootprintInput(
                VehicleType.DIESEL,
                new CargoWeightTons(new BigDecimal("100")),
                new DistanceKm(BigDecimal.ZERO),
                new EfficiencyFactor(new BigDecimal("0.9"))
        );

        CarbonFootprintResult result = calculator.calculate(input);

        assertEquals(0, result.totalKgCo2e().compareTo(new BigDecimal("0.000000")));
    }

    @Test
    void shouldThrowWhenVehicleTypeIsNotSupportedByResolver() {
        VehicleEmissionStrategyResolver resolver = new InMemoryVehicleEmissionStrategyResolver(List.of(
                new ElectricVehicleEmissionStrategy()
        ));
        CarbonFootprintCalculator calculator = new CarbonFootprintCalculator(resolver);

        CarbonFootprintInput input = new CarbonFootprintInput(
                VehicleType.DIESEL,
                new CargoWeightTons(new BigDecimal("1")),
                new DistanceKm(new BigDecimal("10")),
                new EfficiencyFactor(new BigDecimal("1"))
        );

        assertThrows(UnsupportedVehicleTypeException.class, () -> calculator.calculate(input));
    }

    @Test
    void shouldHandleExtremelyLargeButValidValues() {
        CarbonFootprintCalculator calculator = defaultCalculator();

        CarbonFootprintInput input = new CarbonFootprintInput(
                VehicleType.DIESEL,
                new CargoWeightTons(new BigDecimal("100000")),
                new DistanceKm(new BigDecimal("10000000")),
                new EfficiencyFactor(new BigDecimal("0.000001"))
        );

        CarbonFootprintResult result = calculator.calculate(input);

        assertEquals(1, result.totalKgCo2e().compareTo(BigDecimal.ZERO));
        assertEquals(6, result.totalKgCo2e().scale());
    }
}
