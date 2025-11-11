package com.hotel.booking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "first_name", nullable = false)
    private String firstName;
    
    @Column(name = "last_name", nullable = false)
    private String lastName;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Column(name = "phone_number")
    private String phoneNumber;
    
    @Column(name = "preferred_name")
    private String preferredName;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role = UserRole.GUEST;
    
    @Column(name = "preferred_temperature")
    private Float preferredTemperature;
    
    @Column(name = "lighting_preference")
    private String lightingPreference;
    
    @Column(name = "music_preference")
    private String musicPreference;
    
    @Column(name = "voice_control_enabled")
    private boolean voiceControlEnabled = true;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Define the UserRole enum INSIDE the User class
    public enum UserRole {
        GUEST, ADMIN, STAFF
    }
    
    // Constructors
    public User() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.role = UserRole.GUEST; // Default role
    }
    
    public User(String firstName, String lastName, String email, String password, String phoneNumber) {
        this();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.preferredName = firstName;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getPreferredName() { return preferredName; }
    public void setPreferredName(String preferredName) { this.preferredName = preferredName; }
    
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
    
    public Float getPreferredTemperature() { return preferredTemperature; }
    public void setPreferredTemperature(Float preferredTemperature) { this.preferredTemperature = preferredTemperature; }
    
    public String getLightingPreference() { return lightingPreference; }
    public void setLightingPreference(String lightingPreference) { this.lightingPreference = lightingPreference; }
    
    public String getMusicPreference() { return musicPreference; }
    public void setMusicPreference(String musicPreference) { this.musicPreference = musicPreference; }
    
    public boolean isVoiceControlEnabled() { return voiceControlEnabled; }
    public void setVoiceControlEnabled(boolean voiceControlEnabled) { this.voiceControlEnabled = voiceControlEnabled; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    // Helper method to get full name
    public String getFullName() {
        return firstName + " " + lastName;
    }
}