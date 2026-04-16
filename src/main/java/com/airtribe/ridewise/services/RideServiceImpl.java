package com.airtribe.ridewise.services;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Ride;
import com.airtribe.ridewise.entity.Rider;
import com.airtribe.ridewise.enums.RideStatus;
import com.airtribe.ridewise.enums.VehicleType;
import com.airtribe.ridewise.exceptions.NoDriverAvailableException;
import com.airtribe.ridewise.strategy.drive.RideMatchingStrategy;
import com.airtribe.ridewise.strategy.fare.FareStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.*;

public class RideServiceImpl implements RideService {

    IdGenerator idGenerator = new IdGenerator();
    Map<String , Ride> rides = new LinkedHashMap<>();


    private DriverServiceImpl driverService;
    private RiderServiceImpl riderService;
    private RideMatchingStrategy matchingStrategy;
    private FareStrategy fareStrategy;

    public RideServiceImpl(DriverServiceImpl driverService, RiderServiceImpl riderService, RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {
        this.driverService = driverService;
        this.riderService = riderService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy= fareStrategy;
    }


    public RideServiceImpl() {

    }


  /*  @Override
    public void requestRide(Rider rider, double location, VehicleType vehicleType) {


       Validator.validateRideRequest(rider, location, vehicleType);



        List<Driver> drivers = driverService.getAllDrivers();

        if (drivers.isEmpty()) {
            throw new NoDriverAvailableException("No drivers available");
        }


        List<Driver> filteredDrivers = new ArrayList<>();
        for (Driver d : drivers) {
            if (d.isAvaliable() && d.getVehicleType() == vehicleType) {
                filteredDrivers.add(d);
            }
        }

        if (filteredDrivers.isEmpty()) {
            throw new NoDriverAvailableException("No driver with required vehicle type");
        }


        Driver driver = matchingStrategy.matchDrivers(filteredDrivers, rider);

        if (driver == null) {
            throw new NoDriverAvailableException("No suitable driver found");
        }

        driver.setIsAvaliable(false);

        String rideId = idGenerator.generateRideId();
       rides.put(rideId, rides.get(rideId));

            Ride ride = new Ride( rideId, rider, driver, location, vehicleType);
            rides.put(rideId, ride);
            System.out.println("Ride requested successfully with ID: " + rideId);


    }*/

    public Ride requestRide(Rider rider, List<Driver> drivers, VehicleType vehicleType) {

        Driver driver = matchingStrategy.findDriver(rider, drivers);

        if (driver == null) {
            throw new NoDriverAvailableException("No driver available");
        }

        double distance = rider.getLocation()
                .distanceTo(driver.getCurrentLocation());

        Ride ride = new Ride();
        ride.setRideId(idGenerator.generateRideId());
       ride.setRide(rider);
        ride.setDriver(driver);
        ride.setDistance(distance);
        ride.setVehicleType(vehicleType);
        ride.setStatus(RideStatus.REQUESTED);
        driver.setIsAvaliable(false);

        rides.put(ride.getRideId(), ride);

        return ride;
    }



    @Override
    public void assignDriver(Ride ride , List<Driver> drivers) {

//     Driver driver = matchingStrategy.findDriver(ride.getRide(), drivers);
//
//        if (driver == null) {
//            throw new NoDriverAvailableException("No driver available");
//        }
//
//        ride.setDriver(driver);
//        ride.setStatus(RideStatus.ASSIGNED);
//        driver.setIsAvaliable(false);


        Rider rider = ride.getRider();


        Driver driver = matchingStrategy.findDriver(rider, drivers);

        if (driver == null) {
            throw new NoDriverAvailableException("No driver available");
        }


        ride.setDriver(driver);
        ride.setStatus(RideStatus.ASSIGNED);


        driver.setIsAvaliable(false);



        System.out.println("Driver " + driver.getName() + " assigned to ride " + ride.getRideId());



    }

    @Override
    public void calculateFare(String rideId) {
        if (!rides.containsKey(rideId)) {
            System.out.println("Ride with ID " + rideId + " not found.");
            return;
        }

        Ride ride = rides.get(rideId);
        double fare = fareStrategy.calculateFare(ride.getDistance(), ride.getVehicleType());
        System.out.println("Fare for ride " + rideId + ": $" + fare);


    }

    @Override
    public void completeRide(String rideId) {
        if(!rides.containsKey(rideId)) {
            System.out.println("Ride with ID " + rideId + " not found.");
            return;
        }

        Ride ride = rides.get(rideId);
        ride.setStatus(RideStatus.COMPLETED);
        ride.getDriver().setIsAvaliable(true);
        System.out.println("Ride " + rideId + " completed successfully.");


    }


}



