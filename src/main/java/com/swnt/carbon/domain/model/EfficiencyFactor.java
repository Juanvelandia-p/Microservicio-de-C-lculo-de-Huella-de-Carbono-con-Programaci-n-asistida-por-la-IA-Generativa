package com.swnt.carbon.domain.model;

import java.math.BigDecimal;
import java.math.MathContext;

import com.swnt.carbon.domain.exception.InvalidInputException;

public final class EfficiencyFactor {

    private static final BigDecimal MIN_EXCLUSIVE = BigDecimal.ZERO;
    private static final BigDecimal MAX = new BigDecimal("100");
    private static final String FIELD_NAME = "factorEficiencia";

    private final BigDecimal value;

    public EfficiencyFactor(BigDecimal value) {
        if (value == null) {
            throw new InvalidInputException("Entrada inválida: el campo '" + FIELD_NAME + "' es obligatorio.");
        }
        if (value.compareTo(MIN_EXCLUSIVE) <= 0) {
            throw new InvalidInputException("Entrada inválida: '" + FIELD_NAME + "' debe ser mayor que cero. Valor recibido: " + value);
        }
        if (value.compareTo(MAX) > 0) {
            throw new InvalidInputException("Entrada inválida: '" + FIELD_NAME + "' excede el máximo permitido (" + MAX + "). Valor recibido: " + value);
        }
        this.value = value.stripTrailingZeros();
    }

    public BigDecimal value() {
        return value;
    }

    public BigDecimal emissionAdjustment() {
        return BigDecimal.ONE.divide(value, MathContext.DECIMAL64);
    }
}
