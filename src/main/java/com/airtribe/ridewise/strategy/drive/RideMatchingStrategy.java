package com.airtribe.ridewise.strategy.drive;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.Rider;

import java.util.List;

public interface RideMatchingStrategy {
    Driver findDriver(Rider rider, List<Driver> drivers);
}
