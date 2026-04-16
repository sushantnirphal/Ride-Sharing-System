package com.airtribe.ridewise.entity;

public class Rider {
    private String riderId;
    private String name;
    private String phone;
    private Location location;

    public Rider( String name, String phone,Location location) {
        this.riderId = riderId;
        this.name = name;
        this.phone = phone;
        this.location = location;
    }

    public String getRiderId() {
        return riderId;
    }

    public void setRiderId(String riderId) {
        this.riderId = riderId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    @Override
    public String   toString() {
        return "Rider{" +
                "riderId='" + riderId + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", location=" + location +
                '}';
    }
}
