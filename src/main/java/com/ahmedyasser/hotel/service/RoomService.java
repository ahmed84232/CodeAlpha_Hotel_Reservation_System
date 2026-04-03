package com.ahmedyasser.hotel.service;

import com.ahmedyasser.hotel.dao.RoomDao;
import com.ahmedyasser.hotel.dto.RoomDTO;
import com.ahmedyasser.hotel.entity.Room;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class RoomService {

    private final RoomDao roomDao;

    public RoomService(RoomDao roomDao) {
        this.roomDao = roomDao;
    }

    public List<RoomDTO> getRooms(){

        return roomDao.findAll()
                .stream()
                .map(RoomDTO::toDto)
                .toList();
    }

    public RoomDTO getRoomById(Integer roomID){
        Room room = roomDao.findById(roomID)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));

        return RoomDTO.toDto(room);
    }

    @Transactional
    public RoomDTO createRoom(RoomDTO roomDTO){

        Room room = Room.build(roomDTO);
        roomDao.save(room);

        return RoomDTO.toDto(room);
    }

    @Transactional
    public RoomDTO updateRoom(Integer roomID, RoomDTO roomDTO){

        Room room = roomDao.findById(roomID)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));

        if (roomDTO.getPrice() != null){
            room.setPrice(roomDTO.getPrice());
        }

        if (roomDTO.getType() != null){
            room.setType(roomDTO.getType());
        }

        Room updatedRoom = roomDao.saveAndFlush(room);

        return RoomDTO.toDto(updatedRoom);
    }

    @Transactional
    public void deleteRoom(Integer roomID){
        Room room = roomDao.findById(roomID)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));
        roomDao.deleteById(room.getId());
    }
}
