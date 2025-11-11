package com.hotel.booking.entity;

import jakarta.persistence.*;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "guest_preferences")
public class GuestPreference {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String guestId;
    private String preferredName;
    
    @ElementCollection
    @CollectionTable(name = "guest_room_preferences")
    @MapKeyColumn(name = "preference_key")
    @Column(name = "preference_value")
    private Map<String, String> roomPreferences = new HashMap<>();
    
    // Constructors
    public GuestPreference() {}
    
    public GuestPreference(String guestId, String preferredName) {
        this.guestId = guestId;
        this.preferredName = preferredName;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getGuestId() { return guestId; }
    public void setGuestId(String guestId) { this.guestId = guestId; }
    public String getPreferredName() { return preferredName; }
    public void setPreferredName(String preferredName) { this.preferredName = preferredName; }
    public Map<String, String> getRoomPreferences() { return roomPreferences; }
    public void setRoomPreferences(Map<String, String> roomPreferences) { this.roomPreferences = roomPreferences; }
    
    public void addPreference(String key, String value) {
        this.roomPreferences.put(key, value);
    }
    
    public String getPreference(String key) {
        return this.roomPreferences.get(key);
    }
}