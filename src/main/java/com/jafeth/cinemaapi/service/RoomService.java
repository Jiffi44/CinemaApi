package com.jafeth.cinemaapi.service;

import com.jafeth.cinemaapi.entity.Room;
import com.jafeth.cinemaapi.exception.ResourceNotFoundException;
import com.jafeth.cinemaapi.repository.RoomRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private static final Logger logger = LoggerFactory.getLogger(RoomService.class);
    private final RoomRepository roomRepository;

    // Constructor injection av repository
    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room getRoomById(Long roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id " + roomId));
    }

    // Skapar nytt rum
    public Room createRoom(Room room) {
        Room saved = roomRepository.save(room);
        logger.info("admin created room {}", saved.getName());
        return saved;
    }

    // Uppdaterar ett befintligt rum
    public Room updateRoom(Long roomId, Room updatedRoom) {
        Room existing = getRoomById(roomId);
        existing.setName(updatedRoom.getName());
        existing.setMaxGuests(updatedRoom.getMaxGuests());
        existing.setTechnicalEquipment(updatedRoom.getTechnicalEquipment());

        Room saved = roomRepository.save(existing);
        logger.info("admin updated room {}", saved.getId());
        return saved;
    }
    // Tar bort rum
    public void deleteRoom(Long roomId) {
        Room room = getRoomById(roomId);
        roomRepository.delete(room);
    }
}