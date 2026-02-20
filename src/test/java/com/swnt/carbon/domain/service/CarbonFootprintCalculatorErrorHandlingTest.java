package com.swnt.carbon.domain.service;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.swnt.carbon.domain.exception.CalculationException;
import com.swnt.carbon.domain.exception.InvalidInputException;
import com.swnt.carbon.domain.model.CarbonFootprintInput;
import com.swnt.carbon.domain.model.CargoWeightTons;
import com.swnt.carbon.domain.model.DistanceKm;
import com.swnt.carbon.domain.model.EfficiencyFactor;
import com.swnt.carbon.domain.model.VehicleType;

class CarbonFootprintCalculatorErrorHandlingTest {

    @Test
    void shouldThrowWhenResolverIsNullInConstructor() {
        assertThrows(InvalidInputException.class, () -> new CarbonFootprintCalculator(null));
    }

    @Test
    void shouldThrowWhenInputIsNull() {
        VehicleEmissionStrategyResolver resolver = vehicleType -> {
            throw new IllegalStateException("not used");
        };
        CarbonFootprintCalculator calculator = new CarbonFootprintCalculator(resolver);

        assertThrows(InvalidInputException.class, () -> calculator.calculate(null));
    }

    @Test
    void shouldWrapUnexpectedExceptionsAsCalculationException() {
        VehicleEmissionStrategyResolver resolver = vehicleType -> {
            throw new IllegalStateException("boom");
        };
        CarbonFootprintCalculator calculator = new CarbonFootprintCalculator(resolver);

        CarbonFootprintInput input = new CarbonFootprintInput(
                VehicleType.ELECTRICO,
                new CargoWeightTons(new BigDecimal("1")),
                new DistanceKm(new BigDecimal("10")),
                new EfficiencyFactor(new BigDecimal("1"))
        );

        assertThrows(CalculationException.class, () -> calculator.calculate(input));
    }
}
