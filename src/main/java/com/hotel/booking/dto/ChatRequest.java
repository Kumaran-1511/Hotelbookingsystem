package com.hotel.booking.dto;

public class ChatRequest {
    private String message;
    private String roomId;
    private String guestId;
    private boolean voiceCommand;
    
    // Constructors
    public ChatRequest() {}
    
    public ChatRequest(String message, String roomId, String guestId) {
        this.message = message;
        this.roomId = roomId;
        this.guestId = guestId;
    }
    
    // Getters and Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public String getGuestId() { return guestId; }
    public void setGuestId(String guestId) { this.guestId = guestId; }
    public boolean isVoiceCommand() { return voiceCommand; }
    public void setVoiceCommand(boolean voiceCommand) { this.voiceCommand = voiceCommand; }
}