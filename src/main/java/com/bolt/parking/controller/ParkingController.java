package com.bolt.parking.controller;

import com.bolt.parking.dto.ParkRequestDTO;
import com.bolt.parking.dto.ResponseDTO;
import com.bolt.parking.dto.UnParkRequestDTO;
import com.bolt.parking.service.ParkingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parking")
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService){
        this.parkingService = parkingService;
    }

    @PostMapping("/park")
    public ResponseDTO park(@RequestBody ParkRequestDTO requestDTO){
        return parkingService.park(requestDTO);
    }

    @PostMapping("/un-park")
    public ResponseDTO unPark(@RequestBody UnParkRequestDTO requestDTO){
        return parkingService.unPark(requestDTO);
    }

    @GetMapping("/fee")
    public ResponseDTO fee(@RequestBody UnParkRequestDTO requestDTO){
        return parkingService.fee(requestDTO);
    }
}
