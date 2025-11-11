package com.hotel.booking.service;

import com.hotel.booking.entity.User;
import com.hotel.booking.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private UserService userService;
    
    private User testUser;
    
    @BeforeEach
    void setUp() {
        testUser = new User("John", "Doe", "john.doe@email.com", "password123", "+1234567890");
        testUser.setId(1L);
        testUser.setPreferredTemperature(22.0f);
        testUser.setLightingPreference("warm");
        testUser.setMusicPreference("jazz");
        testUser.setVoiceControlEnabled(true);
    }
    
    @Test
    void testCreateUser_Success() {
        // Arrange
        when(userRepository.existsByEmail("john.doe@email.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        
        // Act
        User result = userService.createUser("John", "Doe", "john.doe@email.com", "password123", "+1234567890");
        
        // Assert
        assertNotNull(result);
        assertEquals("John", result.getFirstName());
        assertEquals("Doe", result.getLastName());
        assertEquals("john.doe@email.com", result.getEmail());
        verify(userRepository, times(1)).save(any(User.class));
    }
    
    @Test
    void testCreateUser_EmailAlreadyExists() {
        // Arrange
        when(userRepository.existsByEmail("john.doe@email.com")).thenReturn(true);
        
        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.createUser("John", "Doe", "john.doe@email.com", "password123", "+1234567890");
        });
        
        assertEquals("User with email john.doe@email.com already exists", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }
    
    @Test
    void testGetUserByEmail_Success() {
        // Arrange
        when(userRepository.findByEmail("john.doe@email.com")).thenReturn(Optional.of(testUser));
        
        // Act
        Optional<User> result = userService.getUserByEmail("john.doe@email.com");
        
        // Assert
        assertTrue(result.isPresent());
        assertEquals("john.doe@email.com", result.get().getEmail());
        verify(userRepository, times(1)).findByEmail("john.doe@email.com");
    }
    
    @Test
    void testGetUserByEmail_NotFound() {
        // Arrange
        when(userRepository.findByEmail("nonexistent@email.com")).thenReturn(Optional.empty());
        
        // Act
        Optional<User> result = userService.getUserByEmail("nonexistent@email.com");
        
        // Assert
        assertFalse(result.isPresent());
        verify(userRepository, times(1)).findByEmail("nonexistent@email.com");
    }
    
    @Test
    void testUpdateUserPreferences_Success() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        
        // Act
        User result = userService.updateUserPreferences(1L, 23.5f, "bright", "classical", false);
        
        // Assert
        assertNotNull(result);
        assertEquals(23.5f, result.getPreferredTemperature());
        assertEquals("bright", result.getLightingPreference());
        assertEquals("classical", result.getMusicPreference());
        assertFalse(result.isVoiceControlEnabled());
        verify(userRepository, times(1)).save(testUser);
    }
    
    @Test
    void testUpdateUserPreferences_UserNotFound() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.empty());
        
        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            userService.updateUserPreferences(1L, 23.5f, "bright", "classical", false);
        });
        
        assertEquals("User not found with ID: 1", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }
    
    @Test
    void testUpdateUserRole_Success() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        
        // Act
        User result = userService.updateUserRole(1L, User.UserRole.ADMIN);
        
        // Assert
        assertNotNull(result);
        assertEquals(User.UserRole.ADMIN, result.getRole());
        verify(userRepository, times(1)).save(testUser);
    }
    
    @Test
    void testGetAllUsers() {
        // Arrange
        List<User> expectedUsers = Arrays.asList(testUser);
        when(userRepository.findAll()).thenReturn(expectedUsers);
        
        // Act
        List<User> result = userService.getAllUsers();
        
        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(testUser, result.get(0));
        verify(userRepository, times(1)).findAll();
    }
    
    @Test
    void testDeleteUser_Success() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        
        // Act
        boolean result = userService.deleteUser(1L);
        
        // Assert
        assertTrue(result);
        verify(userRepository, times(1)).delete(testUser);
    }
    
    @Test
    void testDeleteUser_NotFound() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.empty());
        
        // Act
        boolean result = userService.deleteUser(1L);
        
        // Assert
        assertFalse(result);
        verify(userRepository, never()).delete(any(User.class));
    }
}