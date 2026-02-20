package com.swnt.carbon.infrastructure.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.swnt.carbon.domain.service.CarbonFootprintCalculator;
import com.swnt.carbon.domain.service.InMemoryVehicleEmissionStrategyResolver;
import com.swnt.carbon.domain.service.VehicleEmissionStrategyResolver;
import com.swnt.carbon.domain.strategy.DieselVehicleEmissionStrategy;
import com.swnt.carbon.domain.strategy.ElectricVehicleEmissionStrategy;
import com.swnt.carbon.domain.strategy.HybridVehicleEmissionStrategy;
import com.swnt.carbon.domain.strategy.VehicleEmissionStrategy;

@Configuration
public class DomainBeansConfig {

    @Bean
    public VehicleEmissionStrategy electricVehicleEmissionStrategy() {
        return new ElectricVehicleEmissionStrategy();
    }

    @Bean
    public VehicleEmissionStrategy dieselVehicleEmissionStrategy() {
        return new DieselVehicleEmissionStrategy();
    }

    @Bean
    public VehicleEmissionStrategy hybridVehicleEmissionStrategy() {
        return new HybridVehicleEmissionStrategy();
    }

    @Bean
    public VehicleEmissionStrategyResolver vehicleEmissionStrategyResolver(List<VehicleEmissionStrategy> strategies) {
        return new InMemoryVehicleEmissionStrategyResolver(strategies);
    }

    @Bean
    public CarbonFootprintCalculator carbonFootprintCalculator(VehicleEmissionStrategyResolver resolver) {
        return new CarbonFootprintCalculator(resolver);
    }
}
