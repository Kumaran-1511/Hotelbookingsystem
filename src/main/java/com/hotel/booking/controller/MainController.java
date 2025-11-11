package com.hotel.booking.controller;

import com.hotel.booking.entity.Room;
import com.hotel.booking.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collections;
import java.util.List;

@Controller
public class MainController {
    
    @Autowired
    private RoomService roomService;
    
    @GetMapping("/")
    public String home(Model model) {
        try {
            // Get some featured rooms for the homepage
            List<Room> featuredRooms = roomService.getAvailableRooms().stream()
                    .limit(3)
                    .toList();
            
            model.addAttribute("featuredRooms", featuredRooms);
            model.addAttribute("totalRooms", roomService.getAvailableRoomCount());
        } catch (Exception e) {
            // If rooms aren't available yet, show empty list
            model.addAttribute("featuredRooms", Collections.emptyList());
            model.addAttribute("totalRooms", 0);
        }
        
        model.addAttribute("pageTitle", "AI-Powered Hotel Booking");
        model.addAttribute("featuredText", "Experience the future of hospitality with our revolutionary AI Concierge");
        model.addAttribute("aiFeatures", List.of(
            "Voice-controlled room environment",
            "24/7 AI Concierge assistance", 
            "Smart room controls (temperature, lighting, music)",
            "Personalized guest preferences",
            "Predictive service anticipation"
        ));
        
        return "index";
    }
    
    // CHANGED: Removed the /concierge mapping from MainController
    // The concierge page is now handled exclusively by AIConciergeController
    
    @GetMapping("/rooms")
    public String roomsPage(Model model) {
        try {
            List<Room> allRooms = roomService.getAllRooms();
            model.addAttribute("rooms", allRooms);
            model.addAttribute("pageTitle", "Our Rooms & Suites");
            model.addAttribute("roomTypes", Room.RoomType.values());
            
            // Count rooms by type
            long deluxeCount = roomService.getRoomCountByType(Room.RoomType.DELUXE);
            long suiteCount = roomService.getRoomCountByType(Room.RoomType.SUITE);
            long premiumCount = roomService.getRoomCountByType(Room.RoomType.PREMIUM);
            
            model.addAttribute("deluxeCount", deluxeCount);
            model.addAttribute("suiteCount", suiteCount);
            model.addAttribute("premiumCount", premiumCount);
            
        } catch (Exception e) {
            model.addAttribute("rooms", Collections.emptyList());
            model.addAttribute("error", "Unable to load room information.");
        }
        return "rooms";
    }
    
    @GetMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("pageTitle", "About Our AI Hotel");
        model.addAttribute("features", List.of(
            "Revolutionary AI-powered guest experience",
            "Smart rooms with voice control",
            "24/7 intelligent concierge service",
            "Personalized environment controls",
            "Seamless booking and check-in process"
        ));
        return "about";
    }
    
    @GetMapping("/contact")
    public String contactPage(Model model) {
        model.addAttribute("pageTitle", "Contact Us");
        return "contact";
    }
    
    @GetMapping("/test")
    public String testPage(Model model) {
        model.addAttribute("message", "✅ Hotel Booking System is running successfully!");
        model.addAttribute("pageTitle", "System Test");
        return "test";
    }
    
    @GetMapping("/health")
    public String healthCheck() {
        return "OK";
    }
    
    // NEW: Add a demo page for AI concierge features
    @GetMapping("/ai-demo")
    public String aiDemoPage(Model model) {
        model.addAttribute("pageTitle", "AI Concierge Demo");
        model.addAttribute("demoFeatures", List.of(
            "Voice command demonstration",
            "Room control simulation", 
            "Smart environment preview",
            "AI assistant capabilities"
        ));
        return "ai-demo";
    }
}