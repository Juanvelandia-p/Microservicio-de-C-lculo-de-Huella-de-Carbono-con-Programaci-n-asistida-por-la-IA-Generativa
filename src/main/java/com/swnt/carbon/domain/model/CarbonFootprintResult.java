package com.swnt.carbon.domain.model;

import java.math.BigDecimal;

import com.swnt.carbon.domain.exception.InvalidInputException;

public final class CarbonFootprintResult {

    private final BigDecimal totalKgCo2e;

    public CarbonFootprintResult(BigDecimal totalKgCo2e) {
        if (totalKgCo2e == null) {
            throw new InvalidInputException("Entrada inválida: el total de huella de carbono no puede ser nulo.");
        }
        if (totalKgCo2e.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidInputException("Entrada inválida: el total de huella de carbono no puede ser negativo. Valor recibido: " + totalKgCo2e);
        }
        this.totalKgCo2e = totalKgCo2e;
    }

    public BigDecimal totalKgCo2e() {
        return totalKgCo2e;
    }
}
