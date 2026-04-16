package com.airtribe.ridewise.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static final AtomicInteger driverIdCounter = new AtomicInteger(0);
    private static final AtomicInteger rideIdCounter = new AtomicInteger(0);
    private static final AtomicInteger receiptIdCounter = new AtomicInteger(0);
    private static final AtomicInteger riderIdCounter = new AtomicInteger(0);

    public static String generateDriverId() {
        return "DRIVER-" + driverIdCounter.incrementAndGet();
    }

    public static String generateRideId() {
        return "RIDE-" + rideIdCounter.incrementAndGet();
    }

    public static String generateReceiptId() {
        return "RECEIPT-" + receiptIdCounter.incrementAndGet();
    }

    public static String generateRiderId() {
        return "RIDER-" + riderIdCounter.incrementAndGet();
    }

}
