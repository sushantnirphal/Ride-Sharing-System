package com.airtribe.ridewise.util;

import com.airtribe.ridewise.entity.Driver;
import com.airtribe.ridewise.entity.FareReceipt;
import com.airtribe.ridewise.entity.Rider;
import com.airtribe.ridewise.enums.VehicleType;

public class Validator {
    public void validateDriver(Driver driver){
        if(driver.getName() == null || driver.getName().isEmpty()){
            throw new IllegalArgumentException("Driver name cannot be null or empty");
        }
        if(driver.getPhone() == null || driver.getPhone().isEmpty()){
            throw new IllegalArgumentException("Driver phone cannot be null or empty");
        }

        if(driver.getToatlRides() < 0){
            throw new IllegalArgumentException("Total rides cannot be negative");
        }

    }


    public void validateRider(Rider rider){
        if(rider.getName() == null || rider.getName().isEmpty()){
            throw new IllegalArgumentException("Rider name cannot be null or empty");
        }
        if(rider.getPhone() == null ||rider.getPhone().isEmpty()){
            throw new IllegalArgumentException("Rider phone cannot be null or empty");
        }
//        if(rider.getLocation() < 0){
//            throw new IllegalArgumentException("Rider location cannot be negative");
//        }


    }

    public void validateFareRecpit(FareReceipt fareReceipt) {
        if (fareReceipt.getBaseFare() < 0) {
            throw new IllegalArgumentException("Base fare cannot be negative");
        }
        if (fareReceipt.getTotalFare() < 0) {
            throw new IllegalArgumentException("Total fare cannot be negative");
        }
    }



    public static void validateRideRequest(Rider rider, double Location, VehicleType vehicleType) {
        if(rider.getRiderId() == null || rider.getRiderId().isEmpty()){
            throw new IllegalArgumentException("Rider cannot be null");
        }
//        if (rider.getLocation() < 0) {
//            throw new IllegalArgumentException("Pickup location cannot be negative");
//        }

    }
}
