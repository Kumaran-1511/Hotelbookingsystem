package com.hotel.booking.controller;

import com.hotel.booking.service.AIConciergeService;
import com.hotel.booking.service.RoomControlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/concierge")
public class AIConciergeController {
    
    @Autowired
    private AIConciergeService aiConciergeService;
    
    @Autowired
    private RoomControlService roomControlService;
    
    // This is the ONLY mapping for /concierge
    @GetMapping
    public String conciergeDashboard(Model model) {
        model.addAttribute("pageTitle", "AI Concierge");
        model.addAttribute("welcomeMessage", "Hello! I'm your AI Concierge. How can I assist you today?");
        model.addAttribute("quickCommands", getQuickCommands());
        model.addAttribute("roomPresets", getRoomPresets());
        model.addAttribute("demoRooms", getDemoRooms());
        return "concierge";
    }
    
    @GetMapping("/room-controls/{roomNumber}")
    public String roomControls(@PathVariable String roomNumber, Model model) {
        try {
            Map<String, Object> roomStatus = roomControlService.getRoomEnvironment(roomNumber);
            model.addAttribute("roomStatus", roomStatus);
            model.addAttribute("roomNumber", roomNumber);
            model.addAttribute("pageTitle", "Smart Room Controls - Room " + roomNumber);
            model.addAttribute("temperatureRange", Map.of("min", 16, "max", 30));
            model.addAttribute("lightingRange", Map.of("min", 0, "max", 100));
            model.addAttribute("musicOptions", getMusicOptions());
            model.addAttribute("presetOptions", getRoomPresets());
        } catch (Exception e) {
            model.addAttribute("error", "Room not found or not accessible: " + roomNumber);
            model.addAttribute("roomStatus", createDefaultRoomStatus(roomNumber));
        }
        return "room-controls";
    }
    
    @PostMapping("/chat")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> processChat(
            @RequestBody Map<String, String> request) {
        
        try {
            String message = request.get("message");
            String roomNumber = request.get("roomNumber");
            String userEmail = request.get("userEmail");
            
            if (message == null || message.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Message cannot be empty"
                ));
            }
            
            String response;
            
            // Process room-specific commands if room number is provided
            if (roomNumber != null && !roomNumber.trim().isEmpty()) {
                response = roomControlService.executeRoomCommand(message, roomNumber);
                
                // Get updated room status
                Map<String, Object> roomStatus = roomControlService.getRoomEnvironment(roomNumber);
                
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "response", response,
                    "roomStatus", roomStatus,
                    "isRoomCommand", true
                ));
            } else {
                // General concierge chat
                response = "I understand you said: \"" + message + "\". " +
                          "As your AI Concierge, I can help with room controls, services, or information about our hotel amenities.";
                
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "response", response,
                    "isRoomCommand", false
                ));
            }
            
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", "Failed to process message: " + e.getMessage()
            ));
        }
    }
    
    @PostMapping("/voice-command")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> processVoiceCommand(
            @RequestBody Map<String, String> request) {
        
        try {
            String command = request.get("command");
            String roomNumber = request.get("roomNumber");
            String userEmail = request.get("userEmail");
            
            if (command == null || command.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Voice command cannot be empty"
                ));
            }
            
            if (roomNumber == null || roomNumber.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Room number is required for voice commands"
                ));
            }
            
            String response = roomControlService.executeRoomCommand(command, roomNumber);
            Map<String, Object> roomStatus = roomControlService.getRoomEnvironment(roomNumber);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "response", response,
                "roomStatus", roomStatus,
                "commandProcessed", command
            ));
            
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", "Failed to process voice command: " + e.getMessage()
            ));
        }
    }
    
    @PostMapping("/room-control")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> controlRoom(
            @RequestBody Map<String, String> request) {
        
        try {
            String roomNumber = request.get("roomNumber");
            String controlType = request.get("controlType");
            String value = request.get("value");
            
            if (roomNumber == null || roomNumber.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Room number is required"
                ));
            }
            
            if (controlType == null || value == null) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Control type and value are required"
                ));
            }
            
            String message = "";
            
            switch (controlType.toLowerCase()) {
                case "temperature":
                    Float temperature = Float.parseFloat(value);
                    roomControlService.adjustTemperature(roomNumber, temperature);
                    message = "Temperature set to " + temperature + "°C";
                    break;
                    
                case "lighting":
                    Integer lightingLevel = Integer.parseInt(value);
                    roomControlService.adjustLighting(roomNumber, lightingLevel);
                    message = "Lighting level set to " + lightingLevel + "%";
                    break;
                    
                case "curtains":
                    Boolean curtainsOpen = Boolean.parseBoolean(value);
                    roomControlService.controlCurtains(roomNumber, curtainsOpen);
                    message = curtainsOpen ? "Curtains opened" : "Curtains closed";
                    break;
                    
                case "music":
                    roomControlService.controlMusic(roomNumber, value);
                    message = "Now playing: " + value;
                    break;
                    
                case "preset":
                    roomControlService.applyPreset(roomNumber, value);
                    message = value + " mode activated successfully";
                    break;
                    
                default:
                    return ResponseEntity.badRequest().body(Map.of(
                        "success", false,
                        "error", "Unknown control type: " + controlType
                    ));
            }
            
            Map<String, Object> roomStatus = roomControlService.getRoomEnvironment(roomNumber);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", message,
                "roomStatus", roomStatus
            ));
            
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", "Invalid number format: " + e.getMessage()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", e.getMessage()
            ));
        }
    }
    
    @GetMapping("/room-status/{roomNumber}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getRoomStatus(@PathVariable String roomNumber) {
        try {
            Map<String, Object> roomStatus = roomControlService.getRoomEnvironment(roomNumber);
            return ResponseEntity.ok(Map.of(
                "success", true,
                "roomStatus", roomStatus
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", "Failed to get room status: " + e.getMessage()
            ));
        }
    }
    
    @GetMapping("/demo-rooms")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getDemoRooms() {
        try {
            // Return list of demo rooms available for testing
            Map<String, Object> demoRooms = Map.of(
                "101", Map.of("type", "DELUXE", "description", "Deluxe Room with AI Controls"),
                "102", Map.of("type", "DELUXE", "description", "Deluxe Room with Enhanced Features"),
                "201", Map.of("type", "SUITE", "description", "Luxury Suite with Full AI Integration"),
                "202", Map.of("type", "SUITE", "description", "Executive Suite with Premium AI"),
                "301", Map.of("type", "PREMIUM", "description", "Premium Room with AI Experience"),
                "302", Map.of("type", "PREMIUM", "description", "Premium Corner Room with AI Butler")
            );
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "demoRooms", demoRooms
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", e.getMessage()
            ));
        }
    }
    
    // Helper methods
    private Map<String, String> getQuickCommands() {
        return Map.of(
            "temperature", "Set temperature to 22 degrees",
            "lights_on", "Turn on lights",
            "lights_off", "Turn off lights", 
            "lights_dim", "Dim the lights",
            "curtains_open", "Open curtains",
            "curtains_close", "Close curtains",
            "music_jazz", "Play jazz music",
            "music_classical", "Play classical music",
            "wakeup", "Activate wake up mode",
            "sleep", "Activate sleep mode"
        );
    }
    
    private Map<String, String> getRoomPresets() {
        return Map.of(
            "wakeup", "Wake Up Mode",
            "work", "Work Mode", 
            "relax", "Relax Mode",
            "sleep", "Sleep Mode"
        );
    }
    
    private Map<String, String> getMusicOptions() {
        return Map.of(
            "None", "No Music",
            "Jazz", "Smooth Jazz",
            "Classical", "Classical Music",
            "Ambient", "Ambient Sounds", 
            "Nature", "Nature Sounds",
            "Lounge", "Lounge Music",
            "Custom", "Custom Playlist"
        );
    }
    
    private Map<String, Object> getDemoRooms() {
        return Map.of(
            "101", "Deluxe Room",
            "102", "Deluxe Room", 
            "201", "Luxury Suite",
            "202", "Executive Suite",
            "301", "Premium Room",
            "302", "Premium Corner Room"
        );
    }
    
    private Map<String, Object> createDefaultRoomStatus(String roomNumber) {
        return Map.of(
            "roomNumber", roomNumber,
            "roomType", "UNKNOWN",
            "temperature", 22.0,
            "lighting", 50,
            "curtains", "Unknown",
            "music", "None",
            "aiEnabled", false
        );
    }
}