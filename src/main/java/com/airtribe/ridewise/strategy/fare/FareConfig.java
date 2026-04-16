package com.airtribe.ridewise.strategy.fare;

import com.airtribe.ridewise.enums.VehicleType;

import java.util.Map;

public class FareConfig {
    public static final Map<VehicleType, Double> RATE_PER_KM = Map.of(
            VehicleType.BIKE, 10.0,
            VehicleType.AUTO, 15.0,
            VehicleType.SUV, 20.0
    );

    public static final double BASE_FARE = 20.0;
}
