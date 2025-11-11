package com.hotel.booking.service;

import com.hotel.booking.entity.Room;
import com.hotel.booking.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class RoomControlService {
    
    @Autowired
    private RoomRepository roomRepository;
    
    private final Map<String, Room> roomControls = new HashMap<>();
    
    public RoomControlService() {
        // Initialize demo rooms with correct constructor parameters
        initializeDemoRooms();
    }
    
    private void initializeDemoRooms() {
        // Create demo rooms using the correct constructor and enum
        Room room101 = new Room("101", Room.RoomType.DELUXE, new BigDecimal("199.99"), 
                "Spacious deluxe room with city view");
        room101.setTemperature(22.0f);
        room101.setLightingLevel(75);
        room101.setCurtainsOpen(true);
        room101.setMusicPlaying("None");
        
        Room room102 = new Room("102", Room.RoomType.SUITE, new BigDecimal("299.99"), 
                "Luxury suite with premium amenities");
        room102.setTemperature(23.0f);
        room102.setLightingLevel(50);
        room102.setCurtainsOpen(false);
        room102.setMusicPlaying("Classical");
        
        Room room201 = new Room("201", Room.RoomType.PREMIUM, new BigDecimal("249.99"), 
                "Premium room with enhanced features");
        room201.setTemperature(21.0f);
        room201.setLightingLevel(100);
        room201.setCurtainsOpen(true);
        room201.setMusicPlaying("Jazz");
        
        roomControls.put("101", room101);
        roomControls.put("102", room102);
        roomControls.put("201", room201);
    }
    
    public Room getRoomStatus(String roomNumber) {
        // First try to get from database
        Optional<Room> dbRoom = roomRepository.findByRoomNumber(roomNumber);
        if (dbRoom.isPresent()) {
            return dbRoom.get();
        }
        
        // Fallback to demo rooms
        return roomControls.getOrDefault(roomNumber, 
            createDefaultRoom(roomNumber));
    }
    
    private Room createDefaultRoom(String roomNumber) {
        Room defaultRoom = new Room(roomNumber, Room.RoomType.STANDARD, 
                new BigDecimal("149.99"), "Standard comfortable room");
        defaultRoom.setTemperature(22.0f);
        defaultRoom.setLightingLevel(50);
        defaultRoom.setCurtainsOpen(true);
        defaultRoom.setMusicPlaying("None");
        return defaultRoom;
    }
    
    public Room adjustTemperature(String roomNumber, Float temperature) {
        Room room = getRoomStatus(roomNumber);
        
        // Validate temperature range
        if (temperature < 16.0f) temperature = 16.0f;
        if (temperature > 30.0f) temperature = 30.0f;
        
        room.setTemperature(temperature);
        
        // Update in database if it exists there
        Optional<Room> dbRoom = roomRepository.findByRoomNumber(roomNumber);
        if (dbRoom.isPresent()) {
            Room existingRoom = dbRoom.get();
            existingRoom.setTemperature(temperature);
            roomRepository.save(existingRoom);
        } else {
            // Update in local cache
            roomControls.put(roomNumber, room);
        }
        
        return room;
    }
    
    public Room adjustLighting(String roomNumber, Integer level) {
        Room room = getRoomStatus(roomNumber);
        
        // Validate lighting level
        if (level < 0) level = 0;
        if (level > 100) level = 100;
        
        room.setLightingLevel(level);
        
        // Update in database if it exists there
        Optional<Room> dbRoom = roomRepository.findByRoomNumber(roomNumber);
        if (dbRoom.isPresent()) {
            Room existingRoom = dbRoom.get();
            existingRoom.setLightingLevel(level);
            roomRepository.save(existingRoom);
        } else {
            // Update in local cache
            roomControls.put(roomNumber, room);
        }
        
        return room;
    }
    
    public Room controlCurtains(String roomNumber, Boolean open) {
        Room room = getRoomStatus(roomNumber);
        room.setCurtainsOpen(open);
        
        // Update in database if it exists there
        Optional<Room> dbRoom = roomRepository.findByRoomNumber(roomNumber);
        if (dbRoom.isPresent()) {
            Room existingRoom = dbRoom.get();
            existingRoom.setCurtainsOpen(open);
            roomRepository.save(existingRoom);
        } else {
            // Update in local cache
            roomControls.put(roomNumber, room);
        }
        
        return room;
    }
    
    public Room controlMusic(String roomNumber, String musicType) {
        Room room = getRoomStatus(roomNumber);
        room.setMusicPlaying(musicType);
        
        // Update in database if it exists there
        Optional<Room> dbRoom = roomRepository.findByRoomNumber(roomNumber);
        if (dbRoom.isPresent()) {
            Room existingRoom = dbRoom.get();
            existingRoom.setMusicPlaying(musicType);
            roomRepository.save(existingRoom);
        } else {
            // Update in local cache
            roomControls.put(roomNumber, room);
        }
        
        return room;
    }
    
    public Room applyPreset(String roomNumber, String preset) {
        Room room = getRoomStatus(roomNumber);
        
        switch (preset.toLowerCase()) {
            case "wakeup":
                room.setTemperature(23.0f);
                room.setLightingLevel(100);
                room.setCurtainsOpen(true);
                room.setMusicPlaying("Upbeat Morning");
                break;
                
            case "work":
                room.setTemperature(21.0f);
                room.setLightingLevel(80);
                room.setCurtainsOpen(true);
                room.setMusicPlaying("Focus Instrumental");
                break;
                
            case "relax":
                room.setTemperature(24.0f);
                room.setLightingLevel(30);
                room.setCurtainsOpen(false);
                room.setMusicPlaying("Calming Jazz");
                break;
                
            case "sleep":
                room.setTemperature(20.0f);
                room.setLightingLevel(10);
                room.setCurtainsOpen(false);
                room.setMusicPlaying("Nature Sounds");
                break;
                
            default:
                throw new IllegalArgumentException("Unknown preset: " + preset);
        }
        
        // Update in database if it exists there
        Optional<Room> dbRoom = roomRepository.findByRoomNumber(roomNumber);
        if (dbRoom.isPresent()) {
            roomRepository.save(room);
        } else {
            roomControls.put(roomNumber, room);
        }
        
        return room;
    }
    
    public String executeRoomCommand(String command, String roomNumber) {
        String lowerCommand = command.toLowerCase();
        Room currentRoom = getRoomStatus(roomNumber);
        
        if (lowerCommand.contains("temperature") && lowerCommand.contains("increase")) {
            Float newTemp = currentRoom.getTemperature() + 2.0f;
            adjustTemperature(roomNumber, newTemp);
            return "Temperature increased to " + newTemp + "°C";
        }
        else if (lowerCommand.contains("temperature") && lowerCommand.contains("decrease")) {
            Float newTemp = currentRoom.getTemperature() - 2.0f;
            adjustTemperature(roomNumber, newTemp);
            return "Temperature decreased to " + newTemp + "°C";
        }
        else if (lowerCommand.contains("set temperature") || lowerCommand.contains("temperature to")) {
            // Extract temperature number from command
            Float temp = extractTemperatureFromCommand(command);
            if (temp != null) {
                adjustTemperature(roomNumber, temp);
                return "Temperature set to " + temp + "°C";
            }
        }
        else if (lowerCommand.contains("lights on") || lowerCommand.contains("turn on lights")) {
            adjustLighting(roomNumber, 100);
            return "Lights turned on to 100% brightness";
        }
        else if (lowerCommand.contains("lights off") || lowerCommand.contains("turn off lights")) {
            adjustLighting(roomNumber, 0);
            return "Lights turned off";
        }
        else if (lowerCommand.contains("dim lights") || lowerCommand.contains("lights dim")) {
            adjustLighting(roomNumber, 30);
            return "Lights dimmed to 30% for relaxing ambiance";
        }
        else if (lowerCommand.contains("bright lights") || lowerCommand.contains("lights bright")) {
            adjustLighting(roomNumber, 100);
            return "Lights set to maximum brightness";
        }
        else if (lowerCommand.contains("open curtains") || lowerCommand.contains("curtains open")) {
            controlCurtains(roomNumber, true);
            return "Curtains opened to let in natural light";
        }
        else if (lowerCommand.contains("close curtains") || lowerCommand.contains("curtains close")) {
            controlCurtains(roomNumber, false);
            return "Curtains closed for privacy";
        }
        else if (lowerCommand.contains("play music") || lowerCommand.contains("start music")) {
            String musicType = extractMusicTypeFromCommand(command);
            controlMusic(roomNumber, musicType);
            return "Now playing: " + musicType;
        }
        else if (lowerCommand.contains("stop music") || lowerCommand.contains("music off")) {
            controlMusic(roomNumber, "None");
            return "Music stopped";
        }
        else if (lowerCommand.contains("wake up") || lowerCommand.contains("morning mode")) {
            applyPreset(roomNumber, "wakeup");
            return "Wake up preset applied - room ready for your morning!";
        }
        else if (lowerCommand.contains("work mode") || lowerCommand.contains("focus mode")) {
            applyPreset(roomNumber, "work");
            return "Work mode activated - perfect for productivity!";
        }
        else if (lowerCommand.contains("relax") || lowerCommand.contains("chill mode")) {
            applyPreset(roomNumber, "relax");
            return "Relaxation mode activated - time to unwind!";
        }
        else if (lowerCommand.contains("sleep") || lowerCommand.contains("night mode")) {
            applyPreset(roomNumber, "sleep");
            return "Sleep mode activated - sweet dreams!";
        }
        
        return "Command executed: " + command;
    }
    
    private Float extractTemperatureFromCommand(String command) {
        try {
            // Extract numbers from command like "set temperature to 22 degrees"
            String[] words = command.split(" ");
            for (int i = 0; i < words.length; i++) {
                if (words[i].matches("\\d+") || words[i].matches("\\d+\\.\\d+")) {
                    return Float.parseFloat(words[i]);
                }
            }
        } catch (Exception e) {
            // If extraction fails, return default temperature
        }
        return 22.0f; // Default temperature
    }
    
    private String extractMusicTypeFromCommand(String command) {
        String lowerCommand = command.toLowerCase();
        
        if (lowerCommand.contains("jazz")) return "Jazz";
        if (lowerCommand.contains("classical")) return "Classical";
        if (lowerCommand.contains("rock")) return "Rock";
        if (lowerCommand.contains("pop")) return "Pop";
        if (lowerCommand.contains("ambient")) return "Ambient";
        if (lowerCommand.contains("nature")) return "Nature Sounds";
        if (lowerCommand.contains("lounge")) return "Lounge";
        
        return "Relaxing Music"; // Default music type
    }
    
    public Map<String, Object> getRoomEnvironment(String roomNumber) {
        Room room = getRoomStatus(roomNumber);
        
        Map<String, Object> environment = new HashMap<>();
        environment.put("roomNumber", room.getRoomNumber());
        environment.put("roomType", room.getRoomType());
        environment.put("temperature", room.getTemperature());
        environment.put("lighting", room.getLightingLevel());
        environment.put("curtains", room.isCurtainsOpen() ? "Open" : "Closed");
        environment.put("music", room.getMusicPlaying());
        environment.put("aiEnabled", room.isAiConciergeActive());
        
        return environment;
    }
}