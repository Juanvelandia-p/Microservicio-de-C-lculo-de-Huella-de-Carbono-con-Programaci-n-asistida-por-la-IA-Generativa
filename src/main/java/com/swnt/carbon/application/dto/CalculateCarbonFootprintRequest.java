package com.swnt.carbon.application.dto;

import java.math.BigDecimal;

import com.swnt.carbon.domain.model.VehicleType;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public record CalculateCarbonFootprintRequest(
        @NotNull(message = "tipoVehiculo es obligatorio")
        VehicleType tipoVehiculo,

        @NotNull(message = "pesoCargaToneladas es obligatorio")
        @DecimalMin(value = "0.0", inclusive = true, message = "pesoCargaToneladas debe ser mayor o igual a 0")
        @DecimalMax(value = "100000", message = "pesoCargaToneladas excede el máximo permitido")
        BigDecimal pesoCargaToneladas,

        @NotNull(message = "distanciaKm es obligatorio")
        @DecimalMin(value = "0.0", inclusive = true, message = "distanciaKm debe ser mayor o igual a 0")
        @DecimalMax(value = "10000000", message = "distanciaKm excede el máximo permitido")
        BigDecimal distanciaKm,

        @NotNull(message = "factorEficiencia es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "factorEficiencia debe ser mayor que 0")
        @DecimalMax(value = "100", message = "factorEficiencia excede el máximo permitido")
        BigDecimal factorEficiencia
) {
}
