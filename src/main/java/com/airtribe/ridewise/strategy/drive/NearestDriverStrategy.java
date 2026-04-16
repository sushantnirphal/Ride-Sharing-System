package com.airtribe.ridewise.strategy.drive;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Rider;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy{

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {

        Driver nearestDriver = null;
        double minDistance = Double.MAX_VALUE;

        for (Driver driver : drivers) {
//            if (!driver.isAvailable()) continue;
            if (driver.isAvaliable()) {
                double distance = rider.getLocation().distanceTo(driver.getCurrentLocation());
                if (distance < minDistance) {
                    minDistance = distance;
                    nearestDriver = driver;
                }
            }
        }

        return nearestDriver;



    }
}
