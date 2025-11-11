package com.hotel.booking.service;

import com.hotel.booking.entity.Room;
import com.hotel.booking.entity.User;
import com.hotel.booking.repository.RoomRepository;
import com.hotel.booking.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DatabaseInitializationService {
    
    @Autowired
    private RoomRepository roomRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoomControlService roomControlService;
    
    private boolean initialized = false;
    
    @PostConstruct
    public void initializeDatabase() {
        if (initialized) {
            return;
        }
        
        try {
            // Wait a bit to ensure Hibernate has created tables
            Thread.sleep(3000);
            
            System.out.println("🔄 Starting database initialization...");
            
            // Initialize rooms if empty
            if (roomRepository.count() == 0) {
                initializeRooms();
                System.out.println("✅ Rooms initialized successfully");
            } else {
                System.out.println("ℹ  Rooms already exist in database");
            }
            
            // Initialize users if empty
            if (userRepository.count() == 0) {
                initializeUsers();
                System.out.println("✅ Users initialized successfully");
            } else {
                System.out.println("ℹ  Users already exist in database");
            }
            
            // Initialize room controls and presets
            initializeRoomControls();
            System.out.println("✅ Room controls initialized");
            
            initialized = true;
            System.out.println("🎉 Database initialization completed!");
            
            // Display summary
            displayInitializationSummary();
            
        } catch (Exception e) {
            System.err.println("❌ Database initialization failed: " + e.getMessage());
            e.printStackTrace();
            // Don't rethrow - let application continue
        }
    }
    
    private void initializeRooms() {
        // Create rooms with room types that match RoomControlService
        // Using only DELUXE, SUITE, and PREMIUM room types
        
        Room room101 = new Room("101", Room.RoomType.DELUXE, new BigDecimal("199.99"), 
                "Deluxe room with basic AI controls and comfortable amenities");
        room101.setAiConciergeActive(true);
        room101.setTemperature(22.0f);
        room101.setLightingLevel(75);
        room101.setCurtainsOpen(true);
        room101.setMusicPlaying("None");
        
        Room room102 = new Room("102", Room.RoomType.DELUXE, new BigDecimal("249.99"), 
                "Deluxe room with enhanced AI features and premium amenities");
        room102.setAiConciergeActive(true);
        room102.setTemperature(23.0f);
        room102.setLightingLevel(50);
        room102.setCurtainsOpen(false);
        room102.setMusicPlaying("Ambient");
        
        Room room103 = new Room("103", Room.RoomType.DELUXE, new BigDecimal("229.99"), 
                "Deluxe room with city view and advanced AI concierge");
        room103.setAiConciergeActive(true);
        room103.setTemperature(21.5f);
        room103.setLightingLevel(60);
        room103.setCurtainsOpen(true);
        room103.setMusicPlaying("None");
        
        Room room201 = new Room("201", Room.RoomType.SUITE, new BigDecimal("399.99"), 
                "Luxury suite with full AI integration and separate living area");
        room201.setAiConciergeActive(true);
        room201.setTemperature(22.5f);
        room201.setLightingLevel(40);
        room201.setCurtainsOpen(true);
        room201.setMusicPlaying("Classical");
        
        Room room202 = new Room("202", Room.RoomType.SUITE, new BigDecimal("449.99"), 
                "Executive suite with panoramic views and premium AI butler");
        room202.setAiConciergeActive(true);
        room202.setTemperature(23.0f);
        room202.setLightingLevel(80);
        room202.setCurtainsOpen(false);
        room202.setMusicPlaying("Jazz");
        
        Room room301 = new Room("301", Room.RoomType.PREMIUM, new BigDecimal("299.99"), 
                "Premium room with enhanced AI experience and luxury amenities");
        room301.setAiConciergeActive(true);
        room301.setTemperature(24.0f);
        room301.setLightingLevel(65);
        room301.setCurtainsOpen(true);
        room301.setMusicPlaying("Custom");
        
        Room room302 = new Room("302", Room.RoomType.PREMIUM, new BigDecimal("329.99"), 
                "Premium corner room with 24/7 AI butler service");
        room302.setAiConciergeActive(true);
        room302.setTemperature(21.0f);
        room302.setLightingLevel(45);
        room302.setCurtainsOpen(false);
        room302.setMusicPlaying("None");

        // Save all rooms to database
        roomRepository.save(room101);
        roomRepository.save(room102);
        roomRepository.save(room103);
        roomRepository.save(room201);
        roomRepository.save(room202);
        roomRepository.save(room301);
        roomRepository.save(room302);
        
        System.out.println("✅ Created " + roomRepository.count() + " sample rooms with AI capabilities");
    }
    
    private void initializeUsers() {
        // Create regular guests with AI preferences
        User user1 = new User("John", "Smith", "john.smith@email.com", "guest123", "+1234567890");
        user1.setPreferredName("John");
        user1.setPreferredTemperature(22.0f);
        user1.setLightingPreference("warm");
        user1.setMusicPreference("jazz");
        user1.setVoiceControlEnabled(true);
        
        User user2 = new User("Sarah", "Johnson", "sarah.j@email.com", "guest123", "+1234567891");
        user2.setPreferredName("Sarah");
        user2.setPreferredTemperature(23.5f);
        user2.setLightingPreference("bright");
        user2.setMusicPreference("classical");
        user2.setVoiceControlEnabled(true);
        
        User user3 = new User("Mike", "Wilson", "mike.wilson@email.com", "guest123", "+1234567892");
        user3.setPreferredName("Mike");
        user3.setPreferredTemperature(21.0f);
        user3.setLightingPreference("dim");
        user3.setMusicPreference("ambient");
        user3.setVoiceControlEnabled(true);
        
        User user4 = new User("Emily", "Chen", "emily.chen@email.com", "guest123", "+1234567893");
        user4.setPreferredName("Emily");
        user4.setPreferredTemperature(24.0f);
        user4.setLightingPreference("natural");
        user4.setMusicPreference("lounge");
        user4.setVoiceControlEnabled(true);
        
        // Create admin users - Use User.UserRole.ADMIN to access the enum
        User admin = new User("Hotel", "Admin", "admin@hotel.com", "admin123", "+1234567899");
        admin.setRole(User.UserRole.ADMIN);
        admin.setPreferredName("Admin");
        admin.setVoiceControlEnabled(true);
        
        User manager = new User("Robert", "Manager", "manager@hotel.com", "manager123", "+1234567898");
        manager.setRole(User.UserRole.ADMIN);
        manager.setPreferredName("Robert");
        manager.setVoiceControlEnabled(true);
        
        // Create staff user - Use User.UserRole.STAFF to access the enum
        User staff = new User("Lisa", "Concierge", "concierge@hotel.com", "staff123", "+1234567897");
        staff.setRole(User.UserRole.STAFF);
        staff.setPreferredName("Lisa");
        staff.setVoiceControlEnabled(true);

        // Save all users
        userRepository.save(user1);
        userRepository.save(user2);
        userRepository.save(user3);
        userRepository.save(user4);
        userRepository.save(admin);
        userRepository.save(manager);
        userRepository.save(staff);
        
        System.out.println("✅ Created " + userRepository.count() + " sample users (4 guests, 2 admins, 1 staff)");
    }
    
    private void initializeRoomControls() {
        try {
            // Test room control service with various presets
            System.out.println("🔄 Initializing room control presets...");
            
            // Apply different presets to demo rooms to showcase capabilities
            roomControlService.applyPreset("101", "wakeup");
            System.out.println("   - Room 101: Wake Up preset applied");
            
            roomControlService.applyPreset("102", "work");
            System.out.println("   - Room 102: Work Mode preset applied");
            
            roomControlService.applyPreset("201", "relax");
            System.out.println("   - Room 201: Relax Mode preset applied");
            
            roomControlService.applyPreset("202", "sleep");
            System.out.println("   - Room 202: Sleep Mode preset applied");
            
            // Test voice commands on room 301
            roomControlService.executeRoomCommand("set temperature to 23 degrees", "301");
            roomControlService.executeRoomCommand("dim lights", "301");
            roomControlService.executeRoomCommand("play jazz music", "301");
            System.out.println("   - Room 301: Custom settings applied via voice commands");
            
            // Set up room 302 for demonstration
            roomControlService.adjustTemperature("302", 22.0f);
            roomControlService.adjustLighting("302", 85);
            roomControlService.controlCurtains("302", true);
            roomControlService.controlMusic("302", "Nature Sounds");
            System.out.println("   - Room 302: Manual environment settings configured");
            
            System.out.println("✅ Room control presets initialized successfully");
            
        } catch (Exception e) {
            System.err.println("⚠  Room control initialization had issues: " + e.getMessage());
            // Continue anyway - room controls will work with defaults
        }
    }
    
    public void displayInitializationSummary() {
        if (initialized) {
            System.out.println("\n📊 INITIALIZATION SUMMARY:");
            System.out.println("==========================");
            System.out.println("🏨 Rooms: " + roomRepository.count() + " rooms with AI capabilities");
            System.out.println("   - 3 DELUXE rooms ($199-$249)");
            System.out.println("   - 2 SUITE rooms ($399-$449)");
            System.out.println("   - 2 PREMIUM rooms ($299-$329)");
            System.out.println("👥 Users: " + userRepository.count() + " users (4 guests, 2 admins, 1 staff)");
            System.out.println("🤖 AI Features: Voice control, room presets, environment control");
            System.out.println("🎯 Room Types: DELUXE, SUITE, PREMIUM");
            System.out.println("🎵 Music Options: Jazz, Classical, Ambient, Nature, Lounge, Custom");
            System.out.println("🌡  Temperature Range: 16°C - 30°C");
            System.out.println("💡 Lighting Control: 0-100% brightness");
            System.out.println("==========================\n");
        }
    }
    
    // Helper method to check if initialization completed
    public boolean isInitialized() {
        return initialized;
    }
    
    // Method to get initialization status for health checks
    public String getInitializationStatus() {
        if (!initialized) {
            return "IN_PROGRESS";
        }
        
        long roomCount = roomRepository.count();
        long userCount = userRepository.count();
        
        if (roomCount > 0 && userCount > 0) {
            return "COMPLETED - " + roomCount + " rooms, " + userCount + " users";
        } else {
            return "PARTIAL - " + roomCount + " rooms, " + userCount + " users";
        }
    }
}