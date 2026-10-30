package com.mycompany.project1;

public abstract class Ride implements IRide {
    private static int counter = 0;          // static: ONE counter shared by all rides
    private final int rideId;
    private String pickupLocation;
    private final IDateTime pickupTime;      // final + no setter: never changes
    private final IDateTime dropoffTime;     // final + no setter: never changes
    private String dropoffLocation;
    private IDriver driver;

    public Ride(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
                String dropoffLocation, IDriver driver) {
        counter++;                           // 1 for the first ride, 2 for the second, ...
        rideId = counter;
        this.pickupLocation = pickupLocation;
        this.pickupTime = pickupTime;
        this.dropoffTime = dropoffTime;
        this.dropoffLocation = dropoffLocation;
        this.driver = driver;
    }

    public int getRideId() {
        return rideId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public IDateTime getPickupTime() {
        return pickupTime;
    }

    public IDateTime getDropoffTime() {
        return dropoffTime;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public IDriver getDriver() {
        return driver;
    }

    public void setDriver(IDriver driver) {
        this.driver = driver;
    }


    
    public int compareTo(IRide other) {
        return pickupLocation.compareTo(other.getPickupLocation());
    }

    public String toString() {
        return "Ride " + rideId + " | " + pickupLocation + " " + pickupTime.format()
                + " -> " + dropoffLocation + " " + dropoffTime.format()
                + " | Driver " + driver.getId() + " " + driver.getName();
    }
}
