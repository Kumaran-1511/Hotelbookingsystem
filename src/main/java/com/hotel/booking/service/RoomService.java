package com.hotel.booking.service;

import com.hotel.booking.entity.Room;
import com.hotel.booking.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    
    @Autowired
    private RoomRepository roomRepository;
    
    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailableTrue();
    }
    
    public Room getRoomByNumber(String roomNumber) {
        Optional<Room> room = roomRepository.findByRoomNumber(roomNumber);
        return room.orElse(null);
    }
    
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }
    
    public List<Room> getRoomsByType(Room.RoomType roomType) {
        return roomRepository.findByRoomType(roomType);
    }
    
    public List<Room> getAvailableRoomsByType(Room.RoomType roomType) {
        return roomRepository.findByRoomTypeAndAvailableTrue(roomType);
    }
    
    public Room updateRoomAvailability(String roomNumber, boolean available) {
        Optional<Room> roomOpt = roomRepository.findByRoomNumber(roomNumber);
        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            room.setAvailable(available);
            return roomRepository.save(room);
        }
        return null;
    }
    
    public Room updateRoomTemperature(String roomNumber, Float temperature) {
        Optional<Room> roomOpt = roomRepository.findByRoomNumber(roomNumber);
        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            room.setTemperature(temperature);
            return roomRepository.save(room);
        }
        return null;
    }
    
    public Room updateRoomLighting(String roomNumber, Integer lightingLevel) {
        Optional<Room> roomOpt = roomRepository.findByRoomNumber(roomNumber);
        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            room.setLightingLevel(lightingLevel);
            return roomRepository.save(room);
        }
        return null;
    }
    
    public List<Room> getRoomsWithAIConcierge() {
        return roomRepository.findByAiConciergeActiveTrue();
    }
    
    public List<Room> searchRoomsByDescription(String keyword) {
        return roomRepository.findByDescriptionContainingIgnoreCase(keyword);
    }
    
    public long getAvailableRoomCount() {
        return roomRepository.findByAvailableTrue().size();
    }
    
    public long getRoomCountByType(Room.RoomType roomType) {
        return roomRepository.countByRoomType(roomType);
    }
}