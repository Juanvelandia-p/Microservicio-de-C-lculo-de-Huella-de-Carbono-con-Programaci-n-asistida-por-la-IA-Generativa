package com.swnt.carbon.application.service;

import org.springframework.stereotype.Service;

import com.swnt.carbon.application.dto.CalculateCarbonFootprintRequest;
import com.swnt.carbon.application.dto.CalculateCarbonFootprintResponse;
import com.swnt.carbon.domain.model.CarbonFootprintInput;
import com.swnt.carbon.domain.model.CarbonFootprintResult;
import com.swnt.carbon.domain.model.CargoWeightTons;
import com.swnt.carbon.domain.model.DistanceKm;
import com.swnt.carbon.domain.model.EfficiencyFactor;
import com.swnt.carbon.domain.service.CarbonFootprintCalculator;

@Service
public class CarbonFootprintApplicationService {

    private final CarbonFootprintCalculator calculator;

    public CarbonFootprintApplicationService(CarbonFootprintCalculator calculator) {
        this.calculator = calculator;
    }

    public CalculateCarbonFootprintResponse calculate(CalculateCarbonFootprintRequest request) {
        CarbonFootprintInput input = new CarbonFootprintInput(
                request.tipoVehiculo(),
                new CargoWeightTons(request.pesoCargaToneladas()),
                new DistanceKm(request.distanciaKm()),
                new EfficiencyFactor(request.factorEficiencia())
        );

        CarbonFootprintResult result = calculator.calculate(input);

        return new CalculateCarbonFootprintResponse(
                request.tipoVehiculo(),
                result.totalKgCo2e()
        );
    }
}
