package com.hotel.booking.service;

import com.hotel.booking.entity.Booking;
import com.hotel.booking.entity.Room;
import com.hotel.booking.entity.User;
import com.hotel.booking.repository.BookingRepository;
import com.hotel.booking.repository.RoomRepository;
import com.hotel.booking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private RoomRepository roomRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public Booking createBooking(Long userId, String roomNumber, LocalDate checkInDate, 
                                LocalDate checkOutDate, int numberOfGuests, 
                                String specialRequests) {
        
        // Validate user exists
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        User user = userOpt.get();
        
        // Validate room exists and is available
        Optional<Room> roomOpt = roomRepository.findByRoomNumber(roomNumber);
        if (roomOpt.isEmpty()) {
            throw new RuntimeException("Room not found: " + roomNumber);
        }
        Room room = roomOpt.get();
        
        if (!room.isAvailable()) {
            throw new RuntimeException("Room " + roomNumber + " is not available");
        }
        
        // Check if room is available for the selected dates
        if (!isRoomAvailable(roomNumber, checkInDate, checkOutDate)) {
            throw new RuntimeException("Room " + roomNumber + " is not available for the selected dates");
        }
        
        // Validate dates
        if (checkInDate.isBefore(LocalDate.now())) {
            throw new RuntimeException("Check-in date cannot be in the past");
        }
        if (checkOutDate.isBefore(checkInDate)) {
            throw new RuntimeException("Check-out date must be after check-in date");
        }
        
        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoom(room);
        booking.setCheckInDate(checkInDate);
        booking.setCheckOutDate(checkOutDate);
        booking.setNumberOfGuests(numberOfGuests);
        booking.setSpecialRequests(specialRequests);
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        
        // Mark room as unavailable
        room.setAvailable(false);
        roomRepository.save(room);
        
        return bookingRepository.save(booking);
    }
    
    public boolean isRoomAvailable(String roomNumber, LocalDate checkIn, LocalDate checkOut) {
        Optional<Room> roomOpt = roomRepository.findByRoomNumber(roomNumber);
        if (roomOpt.isEmpty() || !roomOpt.get().isAvailable()) {
            return false;
        }
        
        // Check for overlapping bookings
        List<Booking> overlappingBookings = bookingRepository.findOverlappingBookings(
            roomNumber, checkIn, checkOut);
        
        return overlappingBookings.isEmpty();
    }
    
    public List<Room> findAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        return roomRepository.findAvailableRoomsForDates(checkIn, checkOut);
    }
    
    public Booking confirmBooking(Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isEmpty()) {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }
        
        Booking booking = bookingOpt.get();
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }
    
    public Booking checkIn(Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isEmpty()) {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }
        
        Booking booking = bookingOpt.get();
        booking.setStatus(Booking.BookingStatus.CHECKED_IN);
        return bookingRepository.save(booking);
    }
    
    public Booking checkOut(Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isEmpty()) {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }
        
        Booking booking = bookingOpt.get();
        booking.setStatus(Booking.BookingStatus.CHECKED_OUT);
        
        // Make room available again
        Room room = booking.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);
        
        return bookingRepository.save(booking);
    }
    
    public Booking cancelBooking(Long bookingId) {
        Optional<Booking> bookingOpt = bookingRepository.findById(bookingId);
        if (bookingOpt.isEmpty()) {
            throw new RuntimeException("Booking not found with ID: " + bookingId);
        }
        
        Booking booking = bookingOpt.get();
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        
        // Make room available again
        Room room = booking.getRoom();
        room.setAvailable(true);
        roomRepository.save(room);
        
        return bookingRepository.save(booking);
    }
    
    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public double calculateTotalPrice(Booking booking) {
        long nights = ChronoUnit.DAYS.between(booking.getCheckInDate(), booking.getCheckOutDate());
        return booking.getRoom().getPricePerNight().doubleValue() * nights;
    }
    
    public Optional<Booking> getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }
}