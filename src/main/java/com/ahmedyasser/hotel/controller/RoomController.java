package com.ahmedyasser.hotel.controller;

import com.ahmedyasser.hotel.dto.RoomDTO;
import com.ahmedyasser.hotel.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<RoomDTO> getRooms(){
        return roomService.getRooms();
    }

    @GetMapping("/{id}")
    public RoomDTO getRoomById(@PathVariable Integer id){
        return roomService.getRoomById(id);
    }

    @PostMapping
    public RoomDTO createRoom(@RequestBody RoomDTO roomDTO){
        return roomService.createRoom(roomDTO);

    }

    @PutMapping("/{id}")
    public RoomDTO updateRoom(@PathVariable Integer id, @RequestBody RoomDTO roomDTO){
        return roomService.updateRoom(id, roomDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Integer id){
        roomService.deleteRoom(id);
    }
}
