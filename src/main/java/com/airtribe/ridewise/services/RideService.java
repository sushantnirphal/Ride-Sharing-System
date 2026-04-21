package com.airtribe.ridewise.services;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Ride;
import com.airtribe.ridewise.entity.Rider;
import com.airtribe.ridewise.enums.VehicleType;

import java.util.List;

public interface RideService {

    /**
     * Request a ride
     * <p>
     * Assign driver using RideMatchingStrategy
     * <p>
     * Calculate fare using FareStrategy
     * <p>
     * Complete ride
     *
     * @return
     */

        Ride requestRide(Rider rider, List<Driver>drivers, VehicleType vehicleType);


        void assignDriver(Ride ride ,List<Driver> drivers);
        void calculateFare(String rideId);

        void completeRide(String rideId);






}
