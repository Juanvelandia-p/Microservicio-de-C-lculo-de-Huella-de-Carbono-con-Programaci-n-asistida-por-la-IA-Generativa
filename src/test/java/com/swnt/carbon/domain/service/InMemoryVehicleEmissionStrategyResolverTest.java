package com.swnt.carbon.domain.service;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.swnt.carbon.domain.exception.InvalidInputException;
import com.swnt.carbon.domain.exception.UnsupportedVehicleTypeException;
import com.swnt.carbon.domain.model.VehicleType;
import com.swnt.carbon.domain.strategy.DieselVehicleEmissionStrategy;
import com.swnt.carbon.domain.strategy.ElectricVehicleEmissionStrategy;
import com.swnt.carbon.domain.strategy.VehicleEmissionStrategy;

class InMemoryVehicleEmissionStrategyResolverTest {

    @Test
    void shouldResolveExistingStrategy() {
        VehicleEmissionStrategy electric = new ElectricVehicleEmissionStrategy();
        VehicleEmissionStrategyResolver resolver = new InMemoryVehicleEmissionStrategyResolver(List.of(electric));

        VehicleEmissionStrategy resolved = resolver.resolve(VehicleType.ELECTRICO);

        assertSame(electric, resolved);
    }

    @Test
    void shouldThrowWhenResolvingUnsupportedType() {
        VehicleEmissionStrategyResolver resolver = new InMemoryVehicleEmissionStrategyResolver(List.of(
                new ElectricVehicleEmissionStrategy()
        ));

        assertThrows(UnsupportedVehicleTypeException.class, () -> resolver.resolve(VehicleType.DIESEL));
    }

    @Test
    void shouldThrowWhenStrategyListContainsDuplicates() {
        assertThrows(InvalidInputException.class, () -> new InMemoryVehicleEmissionStrategyResolver(List.of(
                new ElectricVehicleEmissionStrategy(),
                new ElectricVehicleEmissionStrategy()
        )));
    }

    @Test
    void shouldThrowWhenStrategyListContainsNullElement() {
        List<VehicleEmissionStrategy> strategies = new ArrayList<>();
        strategies.add(new DieselVehicleEmissionStrategy());
        strategies.add(null);

        assertThrows(InvalidInputException.class, () -> new InMemoryVehicleEmissionStrategyResolver(strategies));
    }

    @Test
    void shouldThrowWhenVehicleTypeIsNull() {
        VehicleEmissionStrategyResolver resolver = new InMemoryVehicleEmissionStrategyResolver(List.of(
                new ElectricVehicleEmissionStrategy()
        ));

        assertThrows(InvalidInputException.class, () -> resolver.resolve(null));
    }
}
