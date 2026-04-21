package com.airtribe.ridewise.entity;

import com.airtribe.ridewise.enums.RideStatus;
import com.airtribe.ridewise.enums.VehicleType;

public class Ride {
    private String rideId;
    private Rider rider;
    private Driver driver;
    private RideStatus  status;
    private double distance;
    private double fareReceipt;
    private VehicleType vehicleType;



    public Ride( Driver driver) {

        this.driver = driver;
        this.status = RideStatus.ASSIGNED;
    }

    public Ride() {
    }

    //    public Ride(String riderId, String location, VehicleType vehicleType) {
//        this.riderId = riderId;
//        this.status = RideStatus.REQUESTED;
//        this.vehicleType = vehicleType;
//    }

    public Ride(String rideId, Rider rider, Driver driver,Location location, VehicleType vehicleType) {
        this.rideId = rideId;
        this.rider=rider;
        this.driver = driver;
        this.status = RideStatus.ASSIGNED;
        this.vehicleType = vehicleType;
    }

    public String getRideId() {
        return rideId;
    }

    public void setRideId(String rideId) {
        this.rideId = rideId;
    }

    public Rider getRide() {
        return rider;
    }

    public void setRide(Rider rider) {
        this.rider = rider;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public RideStatus getStatus() {
        return status;
    }

    public void setStatus(RideStatus status) {
        this.status = status;
    }

    public double getFareReceipt() {
        return fareReceipt;
    }

    public void setFareReceipt(double fareReceipt) {
        this.fareReceipt = fareReceipt;
    }

    public Rider getRider() {
        return rider;
    }

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return "Ride{" +
                "rideId='" + rideId + '\'' +
                ", rider=" + rider +
                ", driver=" + driver +
                ", status=" + status+
                ", distance=" + distance+"Km"+
                ", fareReceipt=" + getFareReceipt() +
                ", vehicleType=" + vehicleType +
                '}';
    }
}
