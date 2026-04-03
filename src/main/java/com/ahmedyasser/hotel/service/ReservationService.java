package com.ahmedyasser.hotel.service;

import com.ahmedyasser.hotel.dao.ReservationDao;
import com.ahmedyasser.hotel.dao.RoomDao;
import com.ahmedyasser.hotel.dto.ReservationDTO;
import com.ahmedyasser.hotel.entity.Reservation;
import com.ahmedyasser.hotel.entity.Room;
import com.ahmedyasser.hotel.enums.ReservationStatus;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationDao reservationDao;
    private final RoomDao roomDao;


    public ReservationService(ReservationDao reservationDao, RoomDao roomDao) {
        this.reservationDao = reservationDao;
        this.roomDao = roomDao;
    }

    public List<ReservationDTO> findAll(){

        return reservationDao.findAll()
                .stream()
                .map(ReservationDTO::toDto)
                .toList();
    }

    public ReservationDTO findById(Integer id){
        Reservation reservation = reservationDao.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return ReservationDTO.toDto(reservation);
    }

    @Transactional
    public ReservationDTO bookRoom(ReservationDTO dto) {

        // Validate dates
        if (dto.getCheckOutDate().isBefore(dto.getCheckInDate()) ||
                dto.getCheckOutDate().isEqual(dto.getCheckInDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Check-out must be after check-in"
            );
        }

        // Get Room
        Room room = roomDao.findById(dto.getRoomId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));

        // Check overlapping bookings
        boolean exists = reservationDao.existsOverlappingReservation(
                room.getId(),
                dto.getCheckInDate(),
                dto.getCheckOutDate()
        );

        if (exists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Room already booked for these dates"
            );
        }

        // Create Reservation
        Reservation reservation = Reservation.build(dto, room);
        Reservation savedReservation = reservationDao.save(reservation);

        return ReservationDTO.toDto(savedReservation);
    }

    public void cancelReservation(Integer id) {

        Reservation reservation = reservationDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation not found"));

        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationDao.save(reservation);
    }
}
