package com.ahmedyasser.hotel.entity;

import com.ahmedyasser.hotel.dto.RoomDTO;
import com.ahmedyasser.hotel.enums.RoomType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoomType type;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private boolean available;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private List<Reservation> reservations;

    static public Room build(RoomDTO roomDTO) {

        Room room = new Room();

        room.setPrice(roomDTO.getPrice());
        room.setType(roomDTO.getType());
        room.setAvailable(true);

        return room;
    }
}