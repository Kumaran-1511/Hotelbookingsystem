package com.hotel.booking.controller;

import com.hotel.booking.entity.Booking;
import com.hotel.booking.entity.Room;
import com.hotel.booking.service.BookingService;
import com.hotel.booking.service.RoomService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/booking")
public class BookingController {
    
    private static final Logger logger = LoggerFactory.getLogger(BookingController.class);
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private RoomService roomService;
    
    @GetMapping
    public String bookingPage(Model model) {
        logger.info("📅 Loading booking page...");
        
        try {
            List<Room> availableRooms = roomService.getAvailableRooms();
            model.addAttribute("rooms", availableRooms);
            model.addAttribute("roomTypes", Room.RoomType.values());
            model.addAttribute("minDate", LocalDate.now().plusDays(1));
            logger.info("✅ Booking page loaded with {} available rooms", availableRooms.size());
        } catch (Exception e) {
            logger.error("❌ Error loading booking page: {}", e.getMessage(), e);
            model.addAttribute("rooms", Collections.emptyList());
            model.addAttribute("error", "Unable to load available rooms. Please try again in a moment.");
        }
        
        model.addAttribute("pageTitle", "Book Your Stay");
        return "booking";
    }
    
    @GetMapping("/available-rooms")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getAvailableRooms(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut) {
        
        logger.info("🛏️ Fetching available rooms for {} to {}", checkIn, checkOut);
        
        try {
            if (checkIn.isBefore(LocalDate.now())) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Check-in date cannot be in the past"
                ));
            }
            
            if (checkOut.isBefore(checkIn)) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Check-out date must be after check-in date"
                ));
            }
            
            List<Room> availableRooms = bookingService.findAvailableRooms(checkIn, checkOut);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "rooms", availableRooms,
                "count", availableRooms.size()
            ));
            
        } catch (Exception e) {
            logger.error("❌ Error fetching available rooms: {}", e.getMessage(), e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", "Failed to fetch available rooms: " + e.getMessage()
            ));
        }
    }
    
    @PostMapping("/create")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> createBooking(
            @RequestBody Map<String, Object> bookingRequest) {
        
        logger.info("📝 Creating booking: {}", bookingRequest);
        
        try {
            Long userId = Long.valueOf(bookingRequest.get("userId").toString());
            String roomNumber = bookingRequest.get("roomNumber").toString();
            LocalDate checkIn = LocalDate.parse(bookingRequest.get("checkInDate").toString());
            LocalDate checkOut = LocalDate.parse(bookingRequest.get("checkOutDate").toString());
            int guests = Integer.parseInt(bookingRequest.get("numberOfGuests").toString());
            String requests = (String) bookingRequest.get("specialRequests");
            
            // Validate inputs
            if (guests <= 0) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Number of guests must be at least 1"
                ));
            }
            
            if (roomNumber == null || roomNumber.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Please select a room"
                ));
            }
            
            Booking booking = bookingService.createBooking(userId, roomNumber, checkIn, checkOut, guests, requests);
            double totalPrice = bookingService.calculateTotalPrice(booking);
            
            logger.info("✅ Booking created successfully: ID {}", booking.getId());
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "bookingId", booking.getId(),
                "totalPrice", totalPrice,
                "message", "Booking created successfully"
            ));
            
        } catch (NumberFormatException e) {
            logger.error("❌ Invalid number format in booking request: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", "Invalid number format in request"
            ));
        } catch (Exception e) {
            logger.error("❌ Error creating booking: {}", e.getMessage(), e);
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", e.getMessage()
            ));
        }
    }
    
    @GetMapping("/my-bookings")
    public String myBookings(@RequestParam Long userId, Model model) {
        logger.info("📋 Loading bookings for user: {}", userId);
        
        try {
            List<Booking> bookings = bookingService.getUserBookings(userId);
            model.addAttribute("bookings", bookings);
            logger.info("✅ Loaded {} bookings for user {}", bookings.size(), userId);
        } catch (Exception e) {
            logger.error("❌ Error loading bookings for user {}: {}", userId, e.getMessage(), e);
            model.addAttribute("error", "Unable to load bookings: " + e.getMessage());
        }
        
        model.addAttribute("pageTitle", "My Bookings");
        return "my-bookings";
    }
    
    // Health check endpoint
    @GetMapping("/health")
    @ResponseBody
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of(
            "status", "OK",
            "service", "Booking Controller",
            "timestamp", LocalDate.now().toString()
        ));
    }
}