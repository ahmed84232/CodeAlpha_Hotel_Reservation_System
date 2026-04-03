package com.ahmedyasser.hotel.dao;


import com.ahmedyasser.hotel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomDao extends JpaRepository<Room, Integer> {

}
