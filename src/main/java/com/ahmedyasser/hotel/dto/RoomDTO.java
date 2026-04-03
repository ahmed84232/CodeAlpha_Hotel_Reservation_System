package com.ahmedyasser.hotel.dto;

import com.ahmedyasser.hotel.entity.Room;
import com.ahmedyasser.hotel.enums.RoomType;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.relational.core.sql.In;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoomDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    @NotNull
    private RoomType type;

    @NotNull
    private Double price;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Boolean isAvailable;

    static public RoomDTO toDto(Room room){

        RoomDTO roomDTO = new RoomDTO();
        roomDTO.setId(room.getId());
        roomDTO.setType(room.getType());
        roomDTO.setPrice(room.getPrice());
        roomDTO.setIsAvailable(room.isAvailable());

        return roomDTO;
    }
}