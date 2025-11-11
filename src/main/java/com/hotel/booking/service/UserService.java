package com.hotel.booking.service;

import com.hotel.booking.entity.User;
import com.hotel.booking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User createUser(String firstName, String lastName, String email, String password, String phoneNumber) {
        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("User with email " + email + " already exists");
        }
        
        User user = new User(firstName, lastName, email, password, phoneNumber);
        return userRepository.save(user);
    }
    
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
    }
    
    public User updateUserPreferences(Long userId, Float preferredTemperature, 
                                    String lightingPreference, String musicPreference, 
                                    Boolean voiceControlEnabled) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        
        User user = userOpt.get();
        
        if (preferredTemperature != null) {
            user.setPreferredTemperature(preferredTemperature);
        }
        if (lightingPreference != null) {
            user.setLightingPreference(lightingPreference);
        }
        if (musicPreference != null) {
            user.setMusicPreference(musicPreference);
        }
        if (voiceControlEnabled != null) {
            user.setVoiceControlEnabled(voiceControlEnabled);
        }
        
        return userRepository.save(user);
    }
    
    public User updateUserRole(Long userId, User.UserRole role) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        
        User user = userOpt.get();
        user.setRole(role);
        return userRepository.save(user);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public List<User> getUsersByRole(User.UserRole role) {
        return userRepository.findByRole(role);
    }
    
    public boolean deleteUser(Long userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isPresent()) {
            userRepository.delete(userOpt.get());
            return true;
        }
        return false;
    }
    
    public User updateUserProfile(Long userId, String firstName, String lastName, 
                                 String phoneNumber, String preferredName) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        
        User user = userOpt.get();
        
        if (firstName != null) user.setFirstName(firstName);
        if (lastName != null) user.setLastName(lastName);
        if (phoneNumber != null) user.setPhoneNumber(phoneNumber);
        if (preferredName != null) user.setPreferredName(preferredName);
        
        return userRepository.save(user);
    }
}