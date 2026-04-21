package com.airtribe.ridewise.strategy.fare;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.enums.VehicleType;
import com.airtribe.ridewise.strategy.drive.RideMatchingStrategy;

import java.util.List;

public class PiorityStrategy implements FareStrategy {


        private FareStrategy baseStrategy;

        public PiorityStrategy(FareStrategy baseStrategy) {
            this.baseStrategy = baseStrategy;
        }



    @Override
    public double calculateFare(double distance, VehicleType vehicleType) {

        double fare = baseStrategy.calculateFare(distance, vehicleType);

        return Math.round(fare * 1.3); // 30% priority charge
    }



}
