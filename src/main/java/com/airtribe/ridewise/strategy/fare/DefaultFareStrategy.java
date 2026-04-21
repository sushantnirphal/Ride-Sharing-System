package com.airtribe.ridewise.strategy.fare;

import com.airtribe.ridewise.enums.VehicleType;

import static com.airtribe.ridewise.strategy.fare.FareConfig.RATE_PER_KM;

public class DefaultFareStrategy implements FareStrategy {

        @Override
        public double calculateFare(double distance, VehicleType vehicleType) {

            // Calculate total fare

            Double rate = RATE_PER_KM.get(vehicleType);

            if (rate == null) {
                throw new IllegalArgumentException("Invalid vehicle type: " + vehicleType);
            }
            return FareConfig.BASE_FARE + Math.round(rate * distance);


        }






}
