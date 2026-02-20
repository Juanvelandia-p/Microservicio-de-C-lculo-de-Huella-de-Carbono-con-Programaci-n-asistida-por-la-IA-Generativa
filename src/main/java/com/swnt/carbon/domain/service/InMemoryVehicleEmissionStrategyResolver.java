package com.swnt.carbon.domain.service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import com.swnt.carbon.domain.exception.InvalidInputException;
import com.swnt.carbon.domain.exception.UnsupportedVehicleTypeException;
import com.swnt.carbon.domain.model.VehicleType;
import com.swnt.carbon.domain.strategy.VehicleEmissionStrategy;

public final class InMemoryVehicleEmissionStrategyResolver implements VehicleEmissionStrategyResolver {

    private final Map<VehicleType, VehicleEmissionStrategy> strategiesByType;

    public InMemoryVehicleEmissionStrategyResolver(List<VehicleEmissionStrategy> strategies) {
        if (strategies == null || strategies.isEmpty()) {
            throw new InvalidInputException("Entrada inválida: debe existir al menos una estrategia de emisiones.");
        }

        Map<VehicleType, VehicleEmissionStrategy> map = new EnumMap<>(VehicleType.class);
        for (VehicleEmissionStrategy strategy : strategies) {
            if (strategy == null) {
                throw new InvalidInputException("Entrada inválida: la lista de estrategias contiene elementos nulos.");
            }
            VehicleType type = strategy.supportedType();
            if (type == null) {
                throw new InvalidInputException("Configuración inválida: una estrategia no define el tipo de vehículo soportado.");
            }
            if (map.containsKey(type)) {
                throw new InvalidInputException("Configuración inválida: existen estrategias duplicadas para el tipo: " + type);
            }
            map.put(type, strategy);
        }

        this.strategiesByType = Map.copyOf(map);
    }

    @Override
    public VehicleEmissionStrategy resolve(VehicleType vehicleType) {
        if (vehicleType == null) {
            throw new InvalidInputException("Entrada inválida: 'tipoVehiculo' es obligatorio.");
        }
        VehicleEmissionStrategy strategy = strategiesByType.get(vehicleType);
        if (strategy == null) {
            throw new UnsupportedVehicleTypeException("Tipo de vehículo no soportado: " + vehicleType);
        }
        return strategy;
    }
}
