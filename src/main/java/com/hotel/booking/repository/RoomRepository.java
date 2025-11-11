package com.hotel.booking.repository;

import com.hotel.booking.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    
    // Find room by room number
    Optional<Room> findByRoomNumber(String roomNumber);
    
    // Find all available rooms
    List<Room> findByAvailableTrue();
    
    // Find rooms by type
    List<Room> findByRoomType(Room.RoomType roomType);
    
    // Find available rooms by type
    List<Room> findByRoomTypeAndAvailableTrue(Room.RoomType roomType);
    
    // Find rooms within price range
    List<Room> findByPricePerNightBetween(Double minPrice, Double maxPrice);
    
    // Find available rooms for specific dates (no overlapping bookings)
    @Query("SELECT r FROM Room r WHERE r.available = true AND r.id NOT IN " +
           "(SELECT b.room.id FROM Booking b WHERE b.status IN ('CONFIRMED', 'CHECKED_IN') AND " +
           "(:checkInDate < b.checkOutDate AND :checkOutDate > b.checkInDate))")
    List<Room> findAvailableRoomsForDates(@Param("checkInDate") LocalDate checkInDate, 
                                         @Param("checkOutDate") LocalDate checkOutDate);
    
    // Find rooms with AI concierge active
    List<Room> findByAiConciergeActiveTrue();
    
    // Find rooms by temperature range
    @Query("SELECT r FROM Room r WHERE r.temperature BETWEEN :minTemp AND :maxTemp")
    List<Room> findByTemperatureBetween(@Param("minTemp") Float minTemp, @Param("maxTemp") Float maxTemp);
    
    // Find rooms by lighting level
    List<Room> findByLightingLevelGreaterThanEqual(Integer minLightingLevel);
    
    // Find rooms with curtains open
    List<Room> findByCurtainsOpenTrue();
    
    // Find rooms with specific music playing
    List<Room> findByMusicPlaying(String musicPlaying);
    
    // Find rooms that are not available
    List<Room> findByAvailableFalse();
    
    // Count rooms by type
    long countByRoomType(Room.RoomType roomType);
    
    // Count available rooms by type
    long countByRoomTypeAndAvailableTrue(Room.RoomType roomType);
    
    // Find rooms ordered by price (ascending)
    List<Room> findByAvailableTrueOrderByPricePerNightAsc();
    
    // Find rooms ordered by price (descending)
    List<Room> findByAvailableTrueOrderByPricePerNightDesc();
    
    // Search rooms by description
    @Query("SELECT r FROM Room r WHERE LOWER(r.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Room> findByDescriptionContainingIgnoreCase(@Param("keyword") String keyword);
    
    // Find rooms with specific amenities (basic search)
    @Query("SELECT r FROM Room r WHERE LOWER(r.description) LIKE LOWER(CONCAT('%', :amenity, '%'))")
    List<Room> findByAmenitiesContaining(@Param("amenity") String amenity);
}