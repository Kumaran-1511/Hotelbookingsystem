package com.hotel.booking.service;

import com.hotel.booking.entity.Booking;
import com.hotel.booking.entity.Room;
import com.hotel.booking.entity.User;
import com.hotel.booking.repository.BookingRepository;
import com.hotel.booking.repository.RoomRepository;
import com.hotel.booking.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {
    
    @Mock
    private BookingRepository bookingRepository;
    
    @Mock
    private RoomRepository roomRepository;
    
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private BookingService bookingService;
    
    private User testUser;
    private Room testRoom;
    private Booking testBooking;
    
    @BeforeEach
    void setUp() {
        testUser = new User("John", "Doe", "john.doe@email.com", "password123", "+1234567890");
        testUser.setId(1L);
        
        testRoom = new Room("101", Room.RoomType.DELUXE, new BigDecimal("199.99"), "Test room");
        testRoom.setId(1L);
        testRoom.setAvailable(true);
        
        testBooking = new Booking();
        testBooking.setId(1L);
        testBooking.setUser(testUser);
        testBooking.setRoom(testRoom);
        testBooking.setCheckInDate(LocalDate.now().plusDays(1));
        testBooking.setCheckOutDate(LocalDate.now().plusDays(3));
        testBooking.setNumberOfGuests(2);
        testBooking.setStatus(Booking.BookingStatus.CONFIRMED);
    }
    
    @Test
    void testCreateBooking_Success() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(roomRepository.findByRoomNumber("101")).thenReturn(Optional.of(testRoom));
        when(bookingRepository.findOverlappingBookings(any(), any(), any())).thenReturn(Arrays.asList());
        when(bookingRepository.save(any(Booking.class))).thenReturn(testBooking);
        when(roomRepository.save(any(Room.class))).thenReturn(testRoom);
        
        // Act
        Booking result = bookingService.createBooking(1L, "101", 
            LocalDate.now().plusDays(1), LocalDate.now().plusDays(3), 2, "Test request");
        
        // Assert
        assertNotNull(result);
        assertEquals(Booking.BookingStatus.CONFIRMED, result.getStatus());
        verify(bookingRepository, times(1)).save(any(Booking.class));
        verify(roomRepository, times(1)).save(any(Room.class));
    }
    
    @Test
    void testCreateBooking_UserNotFound() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.empty());
        
        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            bookingService.createBooking(1L, "101", 
                LocalDate.now().plusDays(1), LocalDate.now().plusDays(3), 2, "Test request");
        });
        
        assertEquals("User not found with ID: 1", exception.getMessage());
    }
    
    @Test
    void testCreateBooking_RoomNotFound() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(roomRepository.findByRoomNumber("101")).thenReturn(Optional.empty());
        
        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            bookingService.createBooking(1L, "101", 
                LocalDate.now().plusDays(1), LocalDate.now().plusDays(3), 2, "Test request");
        });
        
        assertEquals("Room not found: 101", exception.getMessage());
    }
    
    @Test
    void testCheckIn_Success() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(testBooking));
        when(bookingRepository.save(any(Booking.class))).thenReturn(testBooking);
        
        // Act
        Booking result = bookingService.checkIn(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(Booking.BookingStatus.CHECKED_IN, result.getStatus());
        verify(bookingRepository, times(1)).save(testBooking);
    }
    
    @Test
    void testCheckOut_Success() {
        // Arrange
        testBooking.setStatus(Booking.BookingStatus.CHECKED_IN);
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(testBooking));
        when(bookingRepository.save(any(Booking.class))).thenReturn(testBooking);
        when(roomRepository.save(any(Room.class))).thenReturn(testRoom);
        
        // Act
        Booking result = bookingService.checkOut(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(Booking.BookingStatus.CHECKED_OUT, result.getStatus());
        assertTrue(testRoom.isAvailable()); // Room should be available after checkout
        verify(bookingRepository, times(1)).save(testBooking);
        verify(roomRepository, times(1)).save(testRoom);
    }
    
    @Test
    void testGetUserBookings() {
        // Arrange
        List<Booking> expectedBookings = Arrays.asList(testBooking);
        when(bookingRepository.findByUserId(1L)).thenReturn(expectedBookings);
        
        // Act
        List<Booking> result = bookingService.getUserBookings(1L);
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(bookingRepository, times(1)).findByUserId(1L);
    }
    
    @Test
    void testCalculateTotalPrice() {
        // Arrange
        long expectedNights = 2;
        double expectedPrice = 199.99 * expectedNights;
        
        // Act
        double result = bookingService.calculateTotalPrice(testBooking);
        
        // Assert
        assertEquals(expectedPrice, result, 0.01);
    }
    
    @Test
    void testIsRoomAvailable() {
        // Arrange
        when(roomRepository.findByRoomNumber("101")).thenReturn(Optional.of(testRoom));
        when(bookingRepository.findOverlappingBookings(any(), any(), any())).thenReturn(Arrays.asList());
        
        // Act
        boolean result = bookingService.isRoomAvailable("101", 
            LocalDate.now().plusDays(1), LocalDate.now().plusDays(3));
        
        // Assert
        assertTrue(result);
    }
}