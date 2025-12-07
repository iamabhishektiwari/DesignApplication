package com.bolt.parking.model;

import com.bolt.parking.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ParkingLot {
    static final int SPOT_NUM = 100;
    private static final Logger log = LoggerFactory.getLogger(ParkingLot.class);
    private final List<ParkingSpot> parkingSpots;
    private final List<ParkingTicket> activeTickets;

    private final PaymentService paymentService;

    public ParkingLot(PaymentService paymentService){
        this.paymentService = paymentService;
        this.parkingSpots = new ArrayList<>(SPOT_NUM);
        this.activeTickets = new ArrayList<>(SPOT_NUM);

        int bikeSpot = SPOT_NUM/3;
        int carSpot = SPOT_NUM - bikeSpot;

        for (int i=0; i<bikeSpot; i++){
            parkingSpots.add(new ParkingSpot(VehicleType.BIKE));
        }
        for (int i=0;i<carSpot;i++){
            parkingSpots.add(new ParkingSpot(VehicleType.CAR));
        }
    }

    public ParkingSpot getFreeSpot(VehicleType vehicleType){
        return parkingSpots.stream()
                .filter(pr -> pr.getVehicleType().equals(vehicleType) && pr.getStatus().equals(ParkingSpot.SpotStatus.EMPTY))
                .findFirst()
                .orElse(null);
    }

    public ParkingSpot getParkingSpot(String parkingSpotId){
        return parkingSpots.stream()
                .filter(pr -> pr.getId().equals(parkingSpotId))
                .findFirst()
                .orElse(null);
    }

    public ParkingTicket getActiveTicketById(String ticketId){
        return new ArrayList<>(activeTickets).stream()
                .filter(at -> at.getId().equals(ticketId))
                .findFirst()
                .orElse(null);
    }

    public void removeActiveTicket(ParkingTicket ticket){
        parkingSpots.remove(ticket);
    }

    public ParkingSpot freeParkingSpot(String ticketId){
        ParkingTicket ticket = getActiveTicketById(ticketId);
        ParkingSpot spot = getParkingSpot(ticket.getParkingSpotId());
        if (spot != null){
            spot.setStatus(ParkingSpot.SpotStatus.EMPTY);
            removeActiveTicket(ticket);
            return spot;
        }
        return null;
    }

    public ParkingTicket createParkingTicket(VehicleType vehicleType){
        ParkingSpot spot = getFreeSpot(vehicleType);
        if (spot == null)
            return null;
        log.info("Parking spot found for Vehicle [{}]", vehicleType);
        spot.setStatus(ParkingSpot.SpotStatus.BOOKED);
        ParkingTicket ticket = new ParkingTicket(spot.getId());
        activeTickets.add(ticket);
        return ticket;
    }

    public double calculateFee(ParkingTicket ticket){
        ParkingSpot spot = getParkingSpot(ticket.getParkingSpotId());
        if (spot!= null){
             log.info("Found your parking spot [{}]", spot.getId());
             return paymentService.calculateFee(ticket, spot.getVehicleType());
        }
        log.info("Don't see your parking spot for [{}]", ticket.getId());
        return -1;
    }
}
