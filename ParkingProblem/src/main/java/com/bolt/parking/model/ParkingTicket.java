package com.bolt.parking.model;

import java.util.UUID;

public class ParkingTicket {
    private String id;
    private String parkingSpotId;
    private long entryTime;
    private long exitTime;
    private double bill;

    public ParkingTicket(String spotId){
        this.parkingSpotId = spotId;
        this.id = UUID.randomUUID().toString();
        this.entryTime = System.currentTimeMillis();
        this.exitTime = -1;
        this.bill = -1;
    }
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParkingSpotId() {
        return parkingSpotId;
    }

    public void setParkingSpotId(String parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(long entryTime) {
        this.entryTime = entryTime;
    }

    public long getExitTime() {
        return exitTime;
    }

    public void setExitTime(long exitTime) {
        this.exitTime = exitTime;
    }

    public double getBill() {
        return bill;
    }

    public void setBill(double bill) {
        this.bill = bill;
    }
}
