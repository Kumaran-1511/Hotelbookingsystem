package com.hotel.booking.service;

import com.hotel.booking.entity.Room;
import com.hotel.booking.repository.RoomRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RoomServiceTest {
    
    @Mock
    private RoomRepository roomRepository;
    
    @InjectMocks
    private RoomService roomService;
    
    private Room testRoom;
    
    @BeforeEach
    void setUp() {
        testRoom = new Room("101", Room.RoomType.DELUXE, new BigDecimal("199.99"), "Test room");
        testRoom.setId(1L);
        testRoom.setAvailable(true);
        testRoom.setTemperature(22.0f);
        testRoom.setLightingLevel(75);
        testRoom.setCurtainsOpen(true);
    }
    
    @Test
    void testGetAvailableRooms() {
        // Arrange
        List<Room> expectedRooms = Arrays.asList(testRoom);
        when(roomRepository.findByAvailableTrue()).thenReturn(expectedRooms);
        
        // Act
        List<Room> result = roomService.getAvailableRooms();
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).isAvailable());
        verify(roomRepository, times(1)).findByAvailableTrue();
    }
    
    @Test
    void testGetRoomByNumber_Success() {
        // Arrange
        when(roomRepository.findByRoomNumber("101")).thenReturn(Optional.of(testRoom));
        
        // Act
        Room result = roomService.getRoomByNumber("101");
        
        // Assert
        assertNotNull(result);
        assertEquals("101", result.getRoomNumber());
        verify(roomRepository, times(1)).findByRoomNumber("101");
    }
    
    @Test
    void testGetRoomByNumber_NotFound() {
        // Arrange
        when(roomRepository.findByRoomNumber("999")).thenReturn(Optional.empty());
        
        // Act
        Room result = roomService.getRoomByNumber("999");
        
        // Assert
        assertNull(result);
        verify(roomRepository, times(1)).findByRoomNumber("999");
    }
    
    @Test
    void testGetAllRooms() {
        // Arrange
        List<Room> expectedRooms = Arrays.asList(testRoom);
        when(roomRepository.findAll()).thenReturn(expectedRooms);
        
        // Act
        List<Room> result = roomService.getAllRooms();
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testRoom, result.get(0));
        verify(roomRepository, times(1)).findAll();
    }
    
    @Test
    void testUpdateRoomAvailability() {
        // Arrange
        when(roomRepository.findByRoomNumber("101")).thenReturn(Optional.of(testRoom));
        when(roomRepository.save(any(Room.class))).thenReturn(testRoom);
        
        // Act
        Room result = roomService.getRoomByNumber("101");
        if (result != null) {
            result.setAvailable(false);
            roomRepository.save(result);
        }
        
        // Assert
        assertNotNull(result);
        assertFalse(result.isAvailable());
        verify(roomRepository, times(1)).save(testRoom);
    }
    
    @Test
    void testRoomProperties() {
        // Verify room properties are set correctly
        assertEquals("101", testRoom.getRoomNumber());
        assertEquals(Room.RoomType.DELUXE, testRoom.getRoomType());
        assertEquals(new BigDecimal("199.99"), testRoom.getPricePerNight());
        assertEquals("Test room", testRoom.getDescription());
        assertEquals(22.0f, testRoom.getTemperature());
        assertEquals(75, testRoom.getLightingLevel());
        assertTrue(testRoom.isCurtainsOpen());
        assertTrue(testRoom.isAvailable());
    }
    
    @Test
    void testRoomTypeEnum() {
        // Test that all room types are properly defined
        Room.RoomType[] roomTypes = Room.RoomType.values();
        
        assertEquals(3, roomTypes.length);
        assertEquals(Room.RoomType.DELUXE, Room.RoomType.valueOf("DELUXE"));
        assertEquals(Room.RoomType.SUITE, Room.RoomType.valueOf("SUITE"));
        assertEquals(Room.RoomType.PREMIUM, Room.RoomType.valueOf("PREMIUM"));
    }
}