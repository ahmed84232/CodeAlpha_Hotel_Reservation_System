package com.ahmedyasser.hotel.dao;

import com.ahmedyasser.hotel.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface ReservationDao extends JpaRepository<Reservation, Integer> {

    @Query("""
    SELECT COUNT(r) > 0 FROM Reservation r
    WHERE r.room.id = :roomId
    AND r.status = 'BOOKED'
    AND r.checkInDate < :checkOut
    AND r.checkOutDate > :checkIn
""")
    boolean existsOverlappingReservation(
            Integer roomId,
            LocalDate checkIn,
            LocalDate checkOut
    );
}
