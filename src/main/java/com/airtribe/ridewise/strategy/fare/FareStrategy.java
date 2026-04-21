package com.airtribe.ridewise.strategy.fare;

import com.airtribe.ridewise.entity.FareReceipt;
import com.airtribe.ridewise.entity.Ride;
import com.airtribe.ridewise.enums.VehicleType;

public interface FareStrategy {

    double calculateFare(double distance, VehicleType vehicleType);


}
