package com.swnt.carbon.domain.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

import com.swnt.carbon.domain.exception.CalculationException;
import com.swnt.carbon.domain.exception.DomainException;
import com.swnt.carbon.domain.exception.InvalidInputException;
import com.swnt.carbon.domain.model.CarbonFootprintInput;
import com.swnt.carbon.domain.model.CarbonFootprintResult;
import com.swnt.carbon.domain.strategy.VehicleEmissionStrategy;

public final class CarbonFootprintCalculator {

    private final VehicleEmissionStrategyResolver strategyResolver;

    public CarbonFootprintCalculator(VehicleEmissionStrategyResolver strategyResolver) {
        if (strategyResolver == null) {
            throw new InvalidInputException("Entrada inválida: el resolvedor de estrategias es obligatorio.");
        }
        this.strategyResolver = strategyResolver;
    }

    public CarbonFootprintResult calculate(CarbonFootprintInput input) {
        if (input == null) {
            throw new InvalidInputException("Entrada inválida: la entrada del cálculo es obligatoria.");
        }

        try {
            if (input.distanceKm().value().compareTo(BigDecimal.ZERO) == 0) {
                return new CarbonFootprintResult(BigDecimal.ZERO.setScale(6, RoundingMode.HALF_UP));
            }

            VehicleEmissionStrategy strategy = strategyResolver.resolve(input.vehicleType());

            BigDecimal total = strategy.calculateTotalEmission(
                            input.distanceKm(),
                            input.cargoWeightTons(),
                            input.efficiencyFactor()
                    )
                    .setScale(6, RoundingMode.HALF_UP);

            return new CarbonFootprintResult(total);
        } catch (RuntimeException exception) {
            if (exception instanceof DomainException) {
                throw exception;
            }
            throw new CalculationException("Error inesperado durante el cálculo de huella de carbono.", exception);
        }
    }
}
