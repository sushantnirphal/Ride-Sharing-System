package com.airtribe.ridewise.strategy.fare;

import com.airtribe.ridewise.enums.VehicleType;

public class PeakHourStrategy implements FareStrategy{



    private final FareStrategy baseStrategy;

    public PeakHourStrategy(FareStrategy baseStrategy) {
        this.baseStrategy = baseStrategy;
    }

    @Override
    public double calculateFare(double distance, VehicleType vehicleType) {

        double fare = baseStrategy.calculateFare(distance, vehicleType);

        return Math.round(fare * 1.2); // 20% surge

//        double rate =  FareConfig.RATE_PER_KM.get(VehicleType)* distance;
//        return FareConfig.BASE_FARE + (rate * distance);

    }
}
