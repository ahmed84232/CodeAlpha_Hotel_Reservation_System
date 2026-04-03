package com.ahmedyasser.hotel.controller;

import com.ahmedyasser.hotel.dto.ReservationDTO;
import com.ahmedyasser.hotel.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping
    public List<ReservationDTO> getReservations(){
        return reservationService.findAll();
    }

    @GetMapping("/{id}")
    public ReservationDTO getReservation(@PathVariable Integer id){
        return reservationService.findById(id);
    }

    @PostMapping
    public ReservationDTO createReservation(@RequestBody ReservationDTO reservationDTO){
        return reservationService.bookRoom(reservationDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable Integer id){
        reservationService.cancelReservation(id);
    }
}
