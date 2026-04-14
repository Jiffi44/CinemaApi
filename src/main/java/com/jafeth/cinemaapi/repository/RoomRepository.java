package com.jafeth.cinemaapi.repository;

import com.jafeth.cinemaapi.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}