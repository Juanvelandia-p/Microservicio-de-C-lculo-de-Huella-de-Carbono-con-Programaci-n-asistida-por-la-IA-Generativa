package com.swnt.carbon.domain.model;

import java.math.BigDecimal;

import com.swnt.carbon.domain.exception.InvalidInputException;

public final class CargoWeightTons {

    private static final BigDecimal MIN = BigDecimal.ZERO;
    private static final BigDecimal MAX = new BigDecimal("100000");
    private static final String FIELD_NAME = "pesoCargaToneladas";

    private final BigDecimal value;

    public CargoWeightTons(BigDecimal value) {
        if (value == null) {
            throw new InvalidInputException("Entrada inválida: el campo '" + FIELD_NAME + "' es obligatorio.");
        }
        if (value.compareTo(MIN) < 0) {
            throw new InvalidInputException("Entrada inválida: '" + FIELD_NAME + "' no puede ser negativo. Valor recibido: " + value);
        }
        if (value.compareTo(MAX) > 0) {
            throw new InvalidInputException("Entrada inválida: '" + FIELD_NAME + "' excede el máximo permitido (" + MAX + "). Valor recibido: " + value);
        }
        this.value = value.stripTrailingZeros();
    }

    public BigDecimal value() {
        return value;
    }
}
