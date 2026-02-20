package com.swnt.carbon.domain.service;

import com.swnt.carbon.domain.model.VehicleType;
import com.swnt.carbon.domain.strategy.VehicleEmissionStrategy;

public interface VehicleEmissionStrategyResolver {

    VehicleEmissionStrategy resolve(VehicleType vehicleType);
}
