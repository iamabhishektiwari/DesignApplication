package com.bolt.parking.service;

import com.bolt.parking.model.ParkingTicket;
import com.bolt.parking.model.VehicleType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);
    static int BIKE_RATE = 100;
    static int CAR_RATE = 200;

    public double calculateFee(ParkingTicket ticket, VehicleType vehicleType){
        long durationMillis = System.currentTimeMillis() - ticket.getEntryTime();
        double durationHours = durationMillis / (1000.0 * 60 * 60);
        log.info("Calculating fee for duration [{}] hrs", durationHours);
        return switch (vehicleType) {
            case BIKE -> durationHours * BIKE_RATE;
            case CAR  -> durationHours * CAR_RATE;
        };
    }
}
