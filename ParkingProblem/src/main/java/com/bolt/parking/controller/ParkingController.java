package com.bolt.parking.controller;

import com.bolt.parking.dto.ParkRequestDTO;
import com.bolt.parking.dto.ResponseDTO;
import com.bolt.parking.dto.UnParkRequestDTO;
import com.bolt.parking.service.ParkingService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/parking")
public class ParkingController {

    private static final Logger log = LoggerFactory.getLogger(ParkingController.class);
    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService){
        this.parkingService = parkingService;
    }

    @PostMapping("/park")
    public ResponseDTO park(@RequestBody ParkRequestDTO requestDTO){
        log.info("Received Park request - {}", requestDTO);
        return parkingService.park(requestDTO);
    }

    @PostMapping("/un-park")
    public ResponseDTO unPark(@RequestBody UnParkRequestDTO requestDTO){
        log.info("Received Un-Park request - {}", requestDTO);
        return parkingService.unPark(requestDTO);
    }

    @GetMapping("/fee")
    public ResponseDTO fee(@RequestBody UnParkRequestDTO requestDTO){
        log.info("Received Fee request - {}", requestDTO);
        return parkingService.fee(requestDTO);
    }
}
