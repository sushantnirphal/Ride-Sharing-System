package com.airtribe.ridewise.entity;

import com.airtribe.ridewise.enums.VehicleType;

public class Driver {

    private String driverId;
    private String name;
    private String phone;
    private Location currentLocation;
    private boolean isAvaliable;
    private int toatlRides;
    private VehicleType vehicleType;

    public Driver( String name, String phone, Location currentLocation, boolean isAvaliable, int toatlRides , VehicleType vehicleType) {
        this.name = name;
        this.phone=phone;
        this.currentLocation = currentLocation;
        this.isAvaliable = isAvaliable;
        this.toatlRides = toatlRides;
        this.vehicleType=vehicleType;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean isAvaliable() {
        return isAvaliable;
    }

    public void setIsAvaliable(boolean isAvaliable) {
        this.isAvaliable = isAvaliable;
    }

    public int getToatlRides() {
        return toatlRides;
    }

    public void setToatlRides(int toatlRides) {
        this.toatlRides = toatlRides;
    }


    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "driverId='" + driverId + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", location=" + currentLocation +
                ", isAvaliable=" + isAvaliable +
                ", toatlRides=" + toatlRides +", " +
                "vehicleType=" + vehicleType +
                '}';
    }
}
