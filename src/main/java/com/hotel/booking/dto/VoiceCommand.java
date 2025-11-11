package com.hotel.booking.dto;

public class VoiceCommand {
    private String audioData;
    private String roomId;
    private String guestId;
    private String transcribedText;
    
    // Constructors
    public VoiceCommand() {}
    
    public VoiceCommand(String audioData, String roomId, String guestId) {
        this.audioData = audioData;
        this.roomId = roomId;
        this.guestId = guestId;
    }
    
    // Getters and Setters
    public String getAudioData() { return audioData; }
    public void setAudioData(String audioData) { this.audioData = audioData; }
    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public String getGuestId() { return guestId; }
    public void setGuestId(String guestId) { this.guestId = guestId; }
    public String getTranscribedText() { return transcribedText; }
    public void setTranscribedText(String transcribedText) { this.transcribedText = transcribedText; }
}