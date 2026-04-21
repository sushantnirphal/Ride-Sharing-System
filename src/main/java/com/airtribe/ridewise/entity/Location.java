package com.airtribe.ridewise.entity;

public class Location {
    double x, y;

    public Location(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanceTo(Location other) {
        return Math.round( Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2)));
    }

    @Override
    public String toString() {
        return "Location{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
