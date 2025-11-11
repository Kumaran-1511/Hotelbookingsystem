package com.hotel.booking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "room_number", unique = true, nullable = false)
    private String roomNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "room_type")
    private RoomType roomType;
    
    @Column(name = "price")
    private BigDecimal pricePerNight;
    
    private String description;
    
    @Column(name = "ai_concierge_active")
    private boolean aiConciergeActive = true;
    
    private boolean available = true;
    
    private Float temperature = 22.0f;
    
    @Column(name = "lighting_level")
    private Integer lightingLevel = 5;
    
    @Column(name = "curtains_open")
    private boolean curtainsOpen = true;
    
    @Column(name = "music_playing")
    private String musicPlaying;
    
    // Define the RoomType enum INSIDE the Room class
    public enum RoomType {
        STANDARD, DELUXE, SUITE, PRESIDENTIAL, PREMIUM
    }
    
    // Constructors
    public Room() {}
    
    public Room(String roomNumber, RoomType roomType, BigDecimal pricePerNight, String description) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    
    public RoomType getRoomType() { return roomType; }
    public void setRoomType(RoomType roomType) { this.roomType = roomType; }
    
    public BigDecimal getPricePerNight() { return pricePerNight; }
    public void setPricePerNight(BigDecimal pricePerNight) { this.pricePerNight = pricePerNight; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public boolean isAiConciergeActive() { return aiConciergeActive; }
    public void setAiConciergeActive(boolean aiConciergeActive) { this.aiConciergeActive = aiConciergeActive; }
    
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    
    public Float getTemperature() { return temperature; }
    public void setTemperature(Float temperature) { this.temperature = temperature; }
    
    public Integer getLightingLevel() { return lightingLevel; }
    public void setLightingLevel(Integer lightingLevel) { this.lightingLevel = lightingLevel; }
    
    public boolean isCurtainsOpen() { return curtainsOpen; }
    public void setCurtainsOpen(boolean curtainsOpen) { this.curtainsOpen = curtainsOpen; }
    
    public String getMusicPlaying() { return musicPlaying; }
    public void setMusicPlaying(String musicPlaying) { this.musicPlaying = musicPlaying; }

	public int getPrice() {
		// TODO Auto-generated method stub
		return 0;
	}
}