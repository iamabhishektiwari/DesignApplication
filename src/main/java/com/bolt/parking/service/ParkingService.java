package com.bolt.parking.service;

import com.bolt.parking.dto.ParkRequestDTO;
import com.bolt.parking.dto.ResponseDTO;
import com.bolt.parking.dto.UnParkRequestDTO;
import com.bolt.parking.model.ParkingLot;
import com.bolt.parking.model.ParkingSpot;
import com.bolt.parking.model.ParkingTicket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class ParkingService {
    private final ParkingLot parkingLot;
    private final ResponseDTO empty;

    @Autowired
    public ParkingService(ParkingLot parkingLot){
        this.parkingLot = parkingLot;
        this.empty =  new ResponseDTO();
    }

    public ResponseDTO park(ParkRequestDTO requestDTO){
        if (requestDTO == null)
            return empty;
        ParkingTicket ticket = parkingLot.createParkingTicket(requestDTO.vehicleType());
        if (ticket == null)
            return empty;
        return new ResponseDTO(ticket.getId(),
                ticket.getParkingSpotId(),
                requestDTO.vehicleType(),
                new Date(ticket.getEntryTime()),
                null,
                -1);
    }

    public ResponseDTO unPark(UnParkRequestDTO requestDTO) {
        if (requestDTO == null)
            return empty;
        ParkingTicket ticket = parkingLot.getActiveTicketById(requestDTO.parkingTicket());
        if (ticket == null)
            return empty;
        ticket.setExitTime(System.currentTimeMillis());
        double bill = parkingLot.calculateFee(ticket);
        ParkingSpot spot = parkingLot.freeParkingSpot(requestDTO.parkingTicket());

        if (bill < 0 || spot == null)
            return empty;

        return new ResponseDTO(ticket.getId(),
                ticket.getParkingSpotId(),
                spot.getVehicleType(),
                new Date(ticket.getEntryTime()),
                null,
                bill
        );
    }

    public ResponseDTO fee(UnParkRequestDTO requestDTO){
        ParkingTicket ticket = parkingLot.getActiveTicketById(requestDTO.parkingTicket());
        if (ticket == null)
            return empty;
        ParkingSpot spot = parkingLot.getParkingSpot(ticket.getParkingSpotId());
        double bill = parkingLot.calculateFee(ticket);

        if (spot == null || bill < 0)
            return empty;

        return new ResponseDTO(ticket.getId(),
                ticket.getParkingSpotId(),
                spot.getVehicleType(),
                new Date(ticket.getEntryTime()),
                null,
                bill
        );
    }

}
