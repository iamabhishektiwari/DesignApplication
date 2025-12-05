package com.bolt.parking.model;

import java.util.UUID;

public class ParkingSpot {
    public enum SpotStatus{
        BOOKED, EMPTY
    }
    private String id;
    private VehicleType vehicleType;
    private SpotStatus status;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public SpotStatus getStatus() {
        return status;
    }

    public void setStatus(SpotStatus status) {
        this.status = status;
    }

    public ParkingSpot(VehicleType vehicleType){
        this.id = UUID.randomUUID().toString();
        this.status = SpotStatus.EMPTY;
        this.vehicleType = vehicleType;
    }

    public void engageSpot(){
        this.status = SpotStatus.BOOKED;
    }

    public void vacate(){
        this.status = SpotStatus.EMPTY;
    }
}
