package com.airtribe.ridewise.services;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Location;
import com.airtribe.ridewise.exceptions.InvalidDriverId;
import com.airtribe.ridewise.util.IdGenerator;
import com.airtribe.ridewise.util.Validator;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DriverServiceImpl implements DriverService {

    Map<String, Driver> drivers = new LinkedHashMap<>();
    IdGenerator idGenerator;
    Validator validator;

    public DriverServiceImpl() {
        this.idGenerator = new IdGenerator();
        this.validator = new Validator();
    }

    public DriverServiceImpl(IdGenerator idGenerator, Validator validator) {
        this.idGenerator = idGenerator;
        this.validator = validator;
    }

    @Override
    public Driver registerDriver(Driver driver) {
        validator.validateDriver(driver);
        driver.setDriverId(idGenerator.generateDriverId());
        drivers.put(driver.getDriverId(), driver);
        System.out.println("Driver registered successfully: " + driver.getName() + " with ID: " + driver.getDriverId());
        return driver;


    }

    @Override
    public List<Driver> getAllDrivers() {
        return drivers.values().stream().toList();
    }

    @Override
    public List<Driver> getAvailableDrivers() {
        return drivers.values().stream()
                .filter(Driver::isAvaliable)
                .toList();
    }

    @Override
    public Driver getDriverById(String driverId) throws InvalidDriverId {
        if (!drivers.containsKey(driverId)) {
            throw new InvalidDriverId("Driver with ID " + driverId + " not found.");
        } else {
            System.out.println("Driver found: " + drivers.get(driverId).getName());
        }
        return drivers.get(driverId);
    }

    @Override
    public Driver updateDriverLocation(String driverId, Location location) {
        if (drivers.containsKey(driverId)) {
            Driver driver = drivers.get(driverId);
            driver.setCurrentLocation(location);
            System.out.println("Driver location updated successfully for " + driver.getName());
            return driver;
        } else {
            System.out.println("Driver with ID " + driverId + " not found.");
            return null;
        }
    }

    @Override
    public Driver updateDriverAvailability(String driverId, boolean isAvailable) {
        if (drivers.containsKey(driverId)) {
            Driver driver = drivers.get(driverId);
            driver.setIsAvaliable(isAvailable);
            System.out.println("Driver availability updated successfully for " + driver.getName());
            return driver;
        } else {
            System.out.println("Driver with ID " + driverId + " not found.");
        }
        return null;
    }

}
