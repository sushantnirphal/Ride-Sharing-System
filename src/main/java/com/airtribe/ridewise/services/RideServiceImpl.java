package com.airtribe.ridewise.services;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Ride;
import com.airtribe.ridewise.entity.Rider;
import com.airtribe.ridewise.enums.RideStatus;
import com.airtribe.ridewise.enums.VehicleType;
import com.airtribe.ridewise.exceptions.NoDriverAvailableException;
import com.airtribe.ridewise.exceptions.RideNotFoundException;
import com.airtribe.ridewise.strategy.drive.RideMatchingStrategy;
import com.airtribe.ridewise.strategy.fare.FareStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.*;

public class RideServiceImpl implements RideService {

    public IdGenerator idGenerator = new IdGenerator();
    public Map<String , Ride> rides = new LinkedHashMap<>();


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


//    public Ride requestRide(Rider rider,
//                            List<Driver> drivers,
//                            VehicleType vehicleType) {
//
//        String rideId = idGenerator.generateRideId();
//
//        // 1. Filter drivers
//        List<Driver> eligibleDrivers = drivers.stream()
//                .filter(driver -> driver.isAvaliable())
//                .filter(driver -> driver.getVehicleType() == vehicleType)
//                .toList();
//
//        if (eligibleDrivers.isEmpty()) {
//            throw new NoDriverAvailableException("No drivers available");
//        }
//
//        // 2. Match driver using strategy
//        Driver assignedDriver = matchingStrategy.findDriver(rider, eligibleDrivers);
//
//        // 3. Create Ride
//        Ride ride = new Ride();
//        ride.setRideId(IdGenerator.generateRideId());
//        ride.setRider(rider);
//        ride.setDriver(assignedDriver);
//        ride.setVehicleType(vehicleType);
//        ride.setStatus(RideStatus.IN_PROGRESS);
//
////        // 4. Mark driver unavailable
////        assignedDriver.setIsAvaliable(false);
////
////        // 5. Calculate fare
////
////        double fare = fareStrategy.calculateFare(ride);
////        ride.setFareReceipt(fare);
//
//
//        double distance = rider.getLocation()
//                .distanceTo(assignedDriver.getCurrentLocation());
//
//        ride.setDriver(assignedDriver);
//        ride.setDistance(distance);
//
//        assignedDriver.setIsAvaliable(false);
//
//        rides.put(rideId, ride);
//
//        System.out.println("Ride created successfully with ID: " + rideId);
//
//
//        return ride;
//    }

public Ride requestRide(Rider rider,
                        List<Driver> drivers,
                        VehicleType vehicleType) {

    String rideId = idGenerator.generateRideId();

    // 1. Filter drivers
    List<Driver> eligibleDrivers = drivers.stream()
            .filter(Driver::isAvaliable)
            .filter(d -> d.getVehicleType() == vehicleType)
            .toList();

    if (eligibleDrivers.isEmpty()) {
        throw new NoDriverAvailableException("No drivers available");
    }

    // 2. Match driver
    Driver assignedDriver = matchingStrategy.findDriver(rider, eligibleDrivers);

    // 3. Create ride
    Ride ride = new Ride();
    ride.setRideId(rideId);
    ride.setRider(rider);
    ride.setDriver(assignedDriver);
    ride.setVehicleType(vehicleType);
    ride.setStatus(RideStatus.ASSIGNED);

    // 4. Distance
    double distance = rider.getLocation()
            .distanceTo(assignedDriver.getCurrentLocation());
    ride.setDistance(distance);

    // 5. Fare
    double fare = fareStrategy.calculateFare(distance, vehicleType);
    ride.setFareReceipt(fare);

    // 6. Mark driver unavailable
    assignedDriver.setIsAvaliable(false);

    // 7. Save ride
    rides.put(rideId, ride);

    return ride;
}



    @Override
    public void assignDriver(Ride ride , List<Driver> drivers) {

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
