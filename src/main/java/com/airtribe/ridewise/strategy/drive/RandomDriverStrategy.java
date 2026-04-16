package com.airtribe.ridewise.strategy.drive;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Rider;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class RandomDriverStrategy implements RideMatchingStrategy{
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        List<Driver> availableDrivers = drivers.stream()
                .filter(Driver::isAvaliable)
                .collect(Collectors.toList());

        if (availableDrivers.isEmpty()) {
            return null; // No available drivers
        }

        Random random = new Random();
        int randomIndex = random.nextInt(availableDrivers.size());
        return availableDrivers.get(randomIndex);
    }
}
