package com.swnt.carbon.domain.strategy;

import java.math.BigDecimal;
import java.math.MathContext;

import com.swnt.carbon.domain.exception.InvalidInputException;
import com.swnt.carbon.domain.model.CargoWeightTons;
import com.swnt.carbon.domain.model.DistanceKm;
import com.swnt.carbon.domain.model.EfficiencyFactor;
import com.swnt.carbon.domain.model.VehicleType;

public interface VehicleEmissionStrategy {

    VehicleType supportedType();

    BigDecimal baseEmissionFactorKgCo2ePerKm();

    BigDecimal cargoEmissionFactorKgCo2ePerKmPerTon();

    default BigDecimal calculateTotalEmission(
            DistanceKm distanceKm,
            CargoWeightTons cargoWeightTons,
            EfficiencyFactor efficiencyFactor
    ) {
                if (distanceKm == null) {
                        throw new InvalidInputException("Entrada inválida: 'distanciaKm' es obligatorio para calcular emisiones.");
                }
                if (cargoWeightTons == null) {
                        throw new InvalidInputException("Entrada inválida: 'pesoCargaToneladas' es obligatorio para calcular emisiones.");
                }
                if (efficiencyFactor == null) {
                        throw new InvalidInputException("Entrada inválida: 'factorEficiencia' es obligatorio para calcular emisiones.");
                }

                BigDecimal baseFactor = baseEmissionFactorKgCo2ePerKm();
                BigDecimal cargoFactor = cargoEmissionFactorKgCo2ePerKmPerTon();

                if (baseFactor == null || cargoFactor == null) {
                        throw new InvalidInputException("Configuración inválida: los factores de emisión no pueden ser nulos.");
                }
                if (baseFactor.compareTo(BigDecimal.ZERO) < 0 || cargoFactor.compareTo(BigDecimal.ZERO) < 0) {
                        throw new InvalidInputException("Configuración inválida: los factores de emisión no pueden ser negativos.");
                }

        BigDecimal basePlusCargoPerKm = baseFactor
                .add(cargoFactor.multiply(cargoWeightTons.value(), MathContext.DECIMAL64));

        return distanceKm.value()
                .multiply(basePlusCargoPerKm, MathContext.DECIMAL64)
                .multiply(efficiencyFactor.emissionAdjustment(), MathContext.DECIMAL64);
    }
}
