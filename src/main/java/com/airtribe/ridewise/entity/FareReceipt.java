package com.airtribe.ridewise.entity;

public class FareReceipt {
    private String receiptId;
    private String rideId;
    private double baseFare;
    private double totalFare;

    public FareReceipt(String receiptId, String rideId, double baseFare, double totalFare) {
        this.receiptId = receiptId;
        this.rideId = rideId;
        this.baseFare = baseFare;
        this.totalFare = totalFare;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public void setReceiptId(String receiptId) {
        this.receiptId = receiptId;
    }

    public String getRideId() {
        return rideId;
    }

    public void setRideId(String rideId) {
        this.rideId = rideId;
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        this.baseFare = baseFare;
    }

    public double getTotalFare() {
        return totalFare;
    }

    public void setTotalFare(double totalFare) {
        this.totalFare = totalFare;
    }

    @Override
    public String toString() {
        return "FareReceipt{" +
                "receiptId='" + receiptId + '\'' +
                ", rideId='" + rideId + '\'' +
                ", baseFare=" + baseFare +
                ", totalFare=" + totalFare +
                '}';
    }
}
