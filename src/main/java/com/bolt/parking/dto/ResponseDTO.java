package com.bolt.parking.dto;

import com.bolt.parking.model.VehicleType;

import java.util.Date;

public class ResponseDTO {
    private String parkingTicketId;
    private String parkingSpotId;
    private VehicleType vehicleType;
    private Date entryTime;
    private Date exitTime;
    private double bill;

    public String getParkingTicketId() {
        return parkingTicketId;
    }

    public void setParkingTicketId(String parkingTicketId) {
        this.parkingTicketId = parkingTicketId;
    }

    public String getParkingSpotId() {
        return parkingSpotId;
    }

    public void setParkingSpotId(String parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Date entryTime) {
        this.entryTime = entryTime;
    }

    public Date getExitTime() {
        return exitTime;
    }

    public void setExitTime(Date exitTime) {
        this.exitTime = exitTime;
    }

    public double getBill() {
        return bill;
    }

    public void setBill(double bill) {
        this.bill = bill;
    }

    public ResponseDTO(String parkingTicketId, String parkingSpotId, VehicleType vehicleType, Date entryTime, Date exitTime, double bill) {
        this.parkingTicketId = parkingTicketId;
        this.parkingSpotId = parkingSpotId;
        this.vehicleType = vehicleType;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.bill = bill;
    }

    public ResponseDTO(){

    }
}
