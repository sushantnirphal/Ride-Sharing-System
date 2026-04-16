package com.airtribe.ridewise;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Location;
import com.airtribe.ridewise.entity.Ride;
import com.airtribe.ridewise.entity.Rider;
import com.airtribe.ridewise.enums.VehicleType;
import com.airtribe.ridewise.services.*;
import com.airtribe.ridewise.strategy.drive.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.drive.RideMatchingStrategy;
import com.airtribe.ridewise.strategy.fare.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.fare.FareStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.List;
import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        DriverServiceImpl driverService = new DriverServiceImpl();
        Driver driver1 = new Driver("John Doe", "8530627482", new Location(3,4), true, 10, VehicleType.valueOf("BIKE"));
        Driver driver2 = new Driver("Jane Smith", "9876543210",new Location(5,9), true, 15, VehicleType.valueOf("AUTO"));

        driverService.registerDriver(driver1);
        driverService.registerDriver(driver2);
            System.out.println("All Drivers: "+driverService.getAllDrivers());
        System.out.println("Available Drivers: "+driverService.getAvailableDrivers());


        System.out.println(driverService.getDriverById("DRIVER-2"));


        RiderServiceImpl riderService = new RiderServiceImpl();
       Rider rider1 = new Rider("Alice", "1234567890",new Location(4,6));
       Rider rider2 = new Rider("Bob", "0987654321",new Location(7,8));

        riderService.registerRider(rider1);
        riderService.registerRider(rider2);

        System.out.println("All Riders: "+riderService.getAllRiders());

        System.out.println("----------------------------------------------");

        driverService.registerDriver(driver1);
        System.out.println("Driver 1 location: "+driver1.getCurrentLocation());
        driverService.updateDriverLocation(driver1.getDriverId(), new Location(6,7));
        System.out.println("Driver 1 location after update: "+driver1.getCurrentLocation());



        // ---------------- RIDE SERVICE ----------------
        RideServiceImpl rideService = new RideServiceImpl(
                driverService,
                riderService,
                new NearestDriverStrategy(),
                new DefaultFareStrategy()
        );

        // Step 1: Get available drivers
        List<Driver> availableDrivers = driverService.getAvailableDrivers();

        // Step 2: Request Ride
        Ride ride = rideService.requestRide(rider1, availableDrivers, VehicleType.valueOf("SUV"));

        System.out.println("Ride created with ID: " + ride.getRideId());

        // Step 3: Assign Driver (optional if already assigned)
        rideService.assignDriver(ride, availableDrivers);

        // Step 4: Calculate Fare
        rideService.calculateFare(ride.getRideId());

        // Step 5: Complete Ride
        rideService.completeRide(ride.getRideId());

        System.out.println("----------------------------------------------");








    }
}