package com.ahmedyasser.hotel.dto;

import com.ahmedyasser.hotel.entity.Reservation;
import com.ahmedyasser.hotel.enums.ReservationStatus;
import com.ahmedyasser.hotel.enums.RoomType;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private RoomType roomType;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private ReservationStatus status;

    @NotNull
    private Integer roomId;

    @NotBlank
    private String customerName;

    @NotNull
    private LocalDate checkInDate;

    @NotNull
    private LocalDate checkOutDate;

    static public ReservationDTO toDto(Reservation reservation){

        ReservationDTO dto = new ReservationDTO();

        dto.setId(reservation.getId());
        dto.setCustomerName(reservation.getCustomerName());
        dto.setStatus(reservation.getStatus());
        dto.setRoomId(reservation.getRoom().getId());
        dto.setRoomType(reservation.getRoom().getType());
        dto.setCheckInDate(reservation.getCheckInDate());
        dto.setCheckOutDate(reservation.getCheckOutDate());

        System.out.println(dto);

        return dto;
    }
}