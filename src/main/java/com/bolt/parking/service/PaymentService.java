package com.bolt.parking.service;

import com.bolt.parking.model.ParkingTicket;
import com.bolt.parking.model.VehicleType;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    static int BIKE_RATE = 10;
    static int CAR_RATE = 20;

    public double calculateFee(ParkingTicket ticket, VehicleType vehicleType){
        return switch (vehicleType) {
            case BIKE -> (System.currentTimeMillis() - ticket.getEntryTime()) * BIKE_RATE;
            case CAR -> (System.currentTimeMillis() - ticket.getEntryTime()) * CAR_RATE;
        };
    }
}
