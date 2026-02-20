package com.swnt.carbon.domain.strategy;

import java.math.BigDecimal;

import com.swnt.carbon.domain.model.VehicleType;

public final class ElectricVehicleEmissionStrategy implements VehicleEmissionStrategy {

    private static final BigDecimal BASE_FACTOR = new BigDecimal("0.050");
    private static final BigDecimal CARGO_FACTOR = new BigDecimal("0.010");

    @Override
    public VehicleType supportedType() {
        return VehicleType.ELECTRICO;
    }

    @Override
    public BigDecimal baseEmissionFactorKgCo2ePerKm() {
        return BASE_FACTOR;
    }

    @Override
    public BigDecimal cargoEmissionFactorKgCo2ePerKmPerTon() {
        return CARGO_FACTOR;
    }
}
