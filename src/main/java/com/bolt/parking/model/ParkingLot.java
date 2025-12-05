package com.bolt.parking.model;

import com.bolt.parking.service.PaymentService;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ParkingLot {
    static final int SPOT_NUM = 100;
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
                .filter(pr -> pr.getVehicleType().equals(vehicleType))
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
        return activeTickets.stream()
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
        spot.setStatus(ParkingSpot.SpotStatus.BOOKED);
        ParkingTicket ticket = new ParkingTicket(spot.getId());
        activeTickets.add(ticket);
        return ticket;
    }

    public double calculateFee(ParkingTicket ticket){
        ParkingSpot spot = getParkingSpot(ticket.getParkingSpotId());
        if (spot!= null)
             paymentService.calculateFee(ticket, spot.getVehicleType());
        return -1;
    }
}
