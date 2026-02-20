package com.swnt.carbon.domain.model;

import com.swnt.carbon.domain.exception.InvalidInputException;

public final class CarbonFootprintInput {

    private final VehicleType vehicleType;
    private final CargoWeightTons cargoWeightTons;
    private final DistanceKm distanceKm;
    private final EfficiencyFactor efficiencyFactor;

    public CarbonFootprintInput(
            VehicleType vehicleType,
            CargoWeightTons cargoWeightTons,
            DistanceKm distanceKm,
            EfficiencyFactor efficiencyFactor
    ) {
        if (vehicleType == null) {
            throw new InvalidInputException("Entrada inválida: el campo 'tipoVehiculo' es obligatorio.");
        }
        if (cargoWeightTons == null) {
            throw new InvalidInputException("Entrada inválida: el campo 'pesoCargaToneladas' es obligatorio.");
        }
        if (distanceKm == null) {
            throw new InvalidInputException("Entrada inválida: el campo 'distanciaKm' es obligatorio.");
        }
        if (efficiencyFactor == null) {
            throw new InvalidInputException("Entrada inválida: el campo 'factorEficiencia' es obligatorio.");
        }

        this.vehicleType = vehicleType;
        this.cargoWeightTons = cargoWeightTons;
        this.distanceKm = distanceKm;
        this.efficiencyFactor = efficiencyFactor;
    }

    public VehicleType vehicleType() {
        return vehicleType;
    }

    public CargoWeightTons cargoWeightTons() {
        return cargoWeightTons;
    }

    public DistanceKm distanceKm() {
        return distanceKm;
    }

    public EfficiencyFactor efficiencyFactor() {
        return efficiencyFactor;
    }
}
