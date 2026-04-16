package com.airtribe.ridewise.services;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Location;

import java.util.List;

public interface DriverService {

        Driver  registerDriver(Driver driver);
        List<Driver> getAllDrivers();
        List<Driver> getAvailableDrivers();
        Driver getDriverById(String driverId);

        Driver updateDriverLocation(String driverId, Location location);

        Driver updateDriverAvailability(String driverId, boolean isAvailable);


}
