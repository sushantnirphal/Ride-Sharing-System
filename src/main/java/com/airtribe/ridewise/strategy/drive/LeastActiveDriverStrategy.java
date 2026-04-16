package com.airtribe.ridewise.strategy.drive;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Location;
import com.airtribe.ridewise.entity.Rider;

import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy{


    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        Driver leastActiveDriver = null;

        for (Driver driver : drivers) {
            if (driver.isAvaliable()) {
                if (leastActiveDriver == null || driver.getToatlRides() < leastActiveDriver.getToatlRides()) {
                    leastActiveDriver = driver;
                }
            }
        }

        return leastActiveDriver;

    }

}
