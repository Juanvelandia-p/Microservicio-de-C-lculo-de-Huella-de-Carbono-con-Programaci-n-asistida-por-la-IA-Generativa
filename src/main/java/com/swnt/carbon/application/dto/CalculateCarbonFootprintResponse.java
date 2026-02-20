package com.swnt.carbon.application.dto;

import java.math.BigDecimal;

import com.swnt.carbon.domain.model.VehicleType;

public record CalculateCarbonFootprintResponse(
        VehicleType tipoVehiculo,
        BigDecimal totalKgCo2e
) {
}
