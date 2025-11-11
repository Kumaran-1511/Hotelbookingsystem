package com.hotel.booking.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
    
    @Column(name = "check_in_date", nullable = false)
    private LocalDate checkInDate;
    
    @Column(name = "check_out_date", nullable = false)
    private LocalDate checkOutDate;
    
    @Column(name = "number_of_guests", nullable = false)
    private int numberOfGuests;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // AI Concierge Settings for this stay
    @Column(name = "ai_room_preset")
    private String aiRoomPreset;
    
    @Column(name = "special_requests", length = 1000)
    private String specialRequests;
    
    @Column(name = "ai_concierge_enabled")
    private boolean aiConciergeEnabled = true;
    
    @Column(name = "total_amount")
    private Double totalAmount;
    
    // Define the BookingStatus enum INSIDE the Booking class
    public enum BookingStatus {
        PENDING, 
        CONFIRMED, 
        CHECKED_IN, 
        CHECKED_OUT, 
        CANCELLED,
        NO_SHOW
    }
    
    // Constructors
    public Booking() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = BookingStatus.PENDING;
        this.aiConciergeEnabled = true;
    }
    
    public Booking(User user, Room room, LocalDate checkInDate, 
                   LocalDate checkOutDate, int numberOfGuests) {
        this();
        this.user = user;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfGuests = numberOfGuests;
    }
    
    public Booking(User user, Room room, LocalDate checkInDate, 
                   LocalDate checkOutDate, int numberOfGuests, 
                   String specialRequests) {
        this(user, room, checkInDate, checkOutDate, numberOfGuests);
        this.specialRequests = specialRequests;
    }
    
    // Pre-persist method to set timestamps
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Business logic methods
    public boolean isActive() {
        return status == BookingStatus.CONFIRMED || status == BookingStatus.CHECKED_IN;
    }
    
    public boolean canCheckIn() {
        LocalDate today = LocalDate.now();
        return status == BookingStatus.CONFIRMED && 
               (checkInDate.isEqual(today) || checkInDate.isBefore(today));
    }
    
    public boolean canCheckOut() {
        return status == BookingStatus.CHECKED_IN;
    }
    
    public boolean canCancel() {
        return status == BookingStatus.PENDING || status == BookingStatus.CONFIRMED;
    }
    
    public long getNumberOfNights() {
        if (checkInDate != null && checkOutDate != null) {
            return java.time.temporal.ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        }
        return 0;
    }
    
    public boolean isOverlapping(LocalDate otherCheckIn, LocalDate otherCheckOut) {
        if (checkInDate == null || checkOutDate == null || 
            otherCheckIn == null || otherCheckOut == null) {
            return false;
        }
        
        return checkInDate.isBefore(otherCheckOut) && checkOutDate.isAfter(otherCheckIn);
    }
    
    // Getters and Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public User getUser() { 
        return user; 
    }
    
    public void setUser(User user) { 
        this.user = user; 
    }
    
    public Room getRoom() { 
        return room; 
    }
    
    public void setRoom(Room room) { 
        this.room = room; 
    }
    
    public LocalDate getCheckInDate() { 
        return checkInDate; 
    }
    
    public void setCheckInDate(LocalDate checkInDate) { 
        this.checkInDate = checkInDate; 
    }
    
    public LocalDate getCheckOutDate() { 
        return checkOutDate; 
    }
    
    public void setCheckOutDate(LocalDate checkOutDate) { 
        this.checkOutDate = checkOutDate; 
    }
    
    public int getNumberOfGuests() { 
        return numberOfGuests; 
    }
    
    public void setNumberOfGuests(int numberOfGuests) { 
        this.numberOfGuests = numberOfGuests; 
    }
    
    public BookingStatus getStatus() { 
        return status; 
    }
    
    public void setStatus(BookingStatus status) { 
        this.status = status; 
    }
    
    public LocalDateTime getCreatedAt() { 
        return createdAt; 
    }
    
    public void setCreatedAt(LocalDateTime createdAt) { 
        this.createdAt = createdAt; 
    }
    
    public LocalDateTime getUpdatedAt() { 
        return updatedAt; 
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) { 
        this.updatedAt = updatedAt; 
    }
    
    public String getAiRoomPreset() { 
        return aiRoomPreset; 
    }
    
    public void setAiRoomPreset(String aiRoomPreset) { 
        this.aiRoomPreset = aiRoomPreset; 
    }
    
    public String getSpecialRequests() { 
        return specialRequests; 
    }
    
    public void setSpecialRequests(String specialRequests) { 
        this.specialRequests = specialRequests; 
    }
    
    public boolean isAiConciergeEnabled() { 
        return aiConciergeEnabled; 
    }
    
    public void setAiConciergeEnabled(boolean aiConciergeEnabled) { 
        this.aiConciergeEnabled = aiConciergeEnabled; 
    }
    
    public Double getTotalAmount() { 
        return totalAmount; 
    }
    
    public void setTotalAmount(Double totalAmount) { 
        this.totalAmount = totalAmount; 
    }
    
    // Helper methods for AI concierge
    public void applyAIPreset(String preset) {
        this.aiRoomPreset = preset;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void enableAIConcierge() {
        this.aiConciergeEnabled = true;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void disableAIConcierge() {
        this.aiConciergeEnabled = false;
        this.updatedAt = LocalDateTime.now();
    }
    
    // Status transition methods
    public void confirm() {
        if (this.status == BookingStatus.PENDING) {
            this.status = BookingStatus.CONFIRMED;
            this.updatedAt = LocalDateTime.now();
        }
    }
    
    public void checkIn() {
        if (canCheckIn()) {
            this.status = BookingStatus.CHECKED_IN;
            this.updatedAt = LocalDateTime.now();
        }
    }
    
    public void checkOut() {
        if (canCheckOut()) {
            this.status = BookingStatus.CHECKED_OUT;
            this.updatedAt = LocalDateTime.now();
        }
    }
    
    public void cancel() {
        if (canCancel()) {
            this.status = BookingStatus.CANCELLED;
            this.updatedAt = LocalDateTime.now();
        }
    }
    
    // toString method for debugging
    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", user=" + (user != null ? user.getEmail() : "null") +
                ", room=" + (room != null ? room.getRoomNumber() : "null") +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", numberOfGuests=" + numberOfGuests +
                ", status=" + status +
                ", aiConciergeEnabled=" + aiConciergeEnabled +
                '}';
    }
    
    // equals and hashCode methods
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Booking booking = (Booking) o;
        
        return id != null ? id.equals(booking.id) : booking.id == null;
    }
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}