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
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DriverServiceImpl driverService = new DriverServiceImpl();
        RiderServiceImpl riderService = new RiderServiceImpl();
        RideServiceImpl rideService = new RideServiceImpl(
                driverService,
                riderService,
                new NearestDriverStrategy(),
                new DefaultFareStrategy()
        );

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4 View All Drivers");
            System.out.println("5. Request Ride");
            System.out.println("6. Complete Ride");
            System.out.println("7. View Rides");
            System.out.println("8. View Riders");
            System.out.println("9. Exit");
            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {

                    // ---------------- ADD RIDER ----------------

                    case 1:
                        System.out.print("Enter Rider Name: ");
                        String rName = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String rPhone = sc.nextLine();

                        System.out.println("Enter Location (x y): ");
                        System.out.print("Enter X coordinate: ");
                        double rx = sc.nextDouble();
                        System.out.print("Enter Y coordinate: ");
                        double ry = sc.nextDouble();

                        Rider rider = new Rider(rName, rPhone, new Location(rx, ry));
                        riderService.registerRider(rider);
                        break;

                    // ---------------- ADD DRIVER ----------------
                    case 2:
                        System.out.print("Enter Driver Name: ");
                        String dName = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String dPhone = sc.nextLine();

                        System.out.println("Enter Location (x y): ");
                        System.out.print("Enter X coordinate: ");
                        double dx = sc.nextDouble();
                        System.out.print("Enter Y coordinate: ");
                        double dy = sc.nextDouble();

                        System.out.print("Enter Total Rides: ");
                        int totalRides = sc.nextInt();

                        System.out.print("Enter Vehicle Type (BIKE/AUTO/SUV): ");
                        VehicleType type = VehicleType.valueOf(sc.next().toUpperCase());

                        Driver driver = new Driver(dName, dPhone,
                                new Location(dx, dy), true, totalRides, type);

                        driverService.registerDriver(driver);
                        break;

                    // ---------------- VIEW AVAILABLE DRIVERS ----------------
                    case 3:
                        List<Driver> drivers = driverService.getAvailableDrivers();
                        System.out.println("Available Drivers: " + drivers);
                        break;

                    // ---------------- Get All Drivers ----------------
                        case 4:
                            List<Driver> allDrivers = driverService.getAllDrivers();
                            System.out.println("All Drivers: " + allDrivers);
                            break;


                    // ---------------- REQUEST RIDE ----------------
                    case 5:
                        System.out.print("Enter Rider ID: ");
                        String riderId = sc.nextLine();

                        Rider selectedRider = riderService.getAllRiders()
                                .stream()
                                .filter(r -> r.getRiderId().equals(riderId))
                                .findFirst()
                                .orElse(null);

                        if (selectedRider == null) {
                            System.out.println("Rider not found!");
                            break;
                        }

                        System.out.print("Enter Vehicle Type (BIKE/AUTO/SUV): ");
                        VehicleType vType = VehicleType.valueOf(sc.next().toUpperCase());

                        Ride ride = rideService.requestRide(
                                selectedRider,
                                driverService.getAvailableDrivers(),
                                vType
                        );

                        System.out.println("Ride created with ID: " + ride.getRideId());
                        System.out.println("Driver assigned: " + ride.getDriver().getName());
                        System.out.println("Vehicle Type: " + ride.getVehicleType());
                        System.out.println("Total Distance:"+ride.getDistance()+"KM");
                        System.out.println("Fare: " + ride.getFareReceipt());

                        break;

                    // ---------------- COMPLETE RIDE ----------------
                    case 6:
                        System.out.print("Enter Ride ID: ");
                        String rideId = sc.nextLine();

                        rideService.completeRide(rideId);
                        break;

                    // ---------------- VIEW RIDES ----------------
                    case 7:
                        System.out.println("All Rides:");
                        rideService.rides.values().forEach(System.out::println);
                        break;

                    // ---------------- VIEW RIDERS ----------------
                    case 8:
                        System.out.println("All Riders:");
                        System.out.println( riderService.getAllRiders());
                        break;


                    // ---------------- EXIT ----------------
                    case 9:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

    }
}