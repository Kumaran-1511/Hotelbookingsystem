package com.hotel.booking.dto;

import java.time.LocalDateTime;

public class ChatResponse {
    private String response;
    private String roomId;
    private String guestId;
    private LocalDateTime timestamp;
    private boolean requiresAction;
    private String actionType;
    
    // Constructors
    public ChatResponse() {
        this.timestamp = LocalDateTime.now();
    }
    
    public ChatResponse(String response, String roomId, String guestId) {
        this();
        this.response = response;
        this.roomId = roomId;
        this.guestId = guestId;
    }
    
    // Getters and Setters
    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }
    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }
    public String getGuestId() { return guestId; }
    public void setGuestId(String guestId) { this.guestId = guestId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public boolean isRequiresAction() { return requiresAction; }
    public void setRequiresAction(boolean requiresAction) { this.requiresAction = requiresAction; }
    public String getActionType() { return actionType; }
    public void setActionType(String actionType) { this.actionType = actionType; }
}