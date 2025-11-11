package com.hotel.booking.dto;

public class UserRegistrationRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phoneNumber;
    private String preferredName;
    
    // AI Preferences
    private Double preferredTemperature;
    private String lightingPreference;
    private String musicPreference;
    private Boolean voiceControlEnabled;
    
    // Constructors
    public UserRegistrationRequest() {}
    
    public UserRegistrationRequest(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }
    
    // Getters and Setters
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
    
    public Double getPreferredTemperature() { return preferredTemperature; }
    public void setPreferredTemperature(Double preferredTemperature) { this.preferredTemperature = preferredTemperature; }
    
    public String getLightingPreference() { return lightingPreference; }
    public void setLightingPreference(String lightingPreference) { this.lightingPreference = lightingPreference; }
    
    public String getMusicPreference() { return musicPreference; }
    public void setMusicPreference(String musicPreference) { this.musicPreference = musicPreference; }
    
    public Boolean getVoiceControlEnabled() { return voiceControlEnabled; }
    public void setVoiceControlEnabled(Boolean voiceControlEnabled) { this.voiceControlEnabled = voiceControlEnabled; }
}