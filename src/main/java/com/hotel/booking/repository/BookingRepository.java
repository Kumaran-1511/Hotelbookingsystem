package com.hotel.booking.repository;

import com.hotel.booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    // Find all bookings for a specific user
    List<Booking> findByUserId(Long userId);
    
    // Find bookings by status
    List<Booking> findByStatus(Booking.BookingStatus status);
    
    // Find active bookings (confirmed or checked-in) for a specific room
    @Query("SELECT b FROM Booking b WHERE b.room.roomNumber = :roomNumber AND b.status IN ('CONFIRMED', 'CHECKED_IN')")
    List<Booking> findActiveBookingsForRoom(@Param("roomNumber") String roomNumber);
    
    // Find overlapping bookings for a room
    @Query("SELECT b FROM Booking b WHERE b.room.roomNumber = :roomNumber AND " +
           "b.status IN ('CONFIRMED', 'CHECKED_IN') AND " +
           "(:checkInDate < b.checkOutDate AND :checkOutDate > b.checkInDate)")
    List<Booking> findOverlappingBookings(@Param("roomNumber") String roomNumber, 
                                         @Param("checkInDate") LocalDate checkInDate, 
                                         @Param("checkOutDate") LocalDate checkOutDate);
    
    // Find bookings for a specific room
    List<Booking> findByRoomId(Long roomId);
    
    // Find bookings within a date range
    @Query("SELECT b FROM Booking b WHERE b.checkInDate BETWEEN :startDate AND :endDate OR b.checkOutDate BETWEEN :startDate AND :endDate")
    List<Booking> findBookingsInDateRange(@Param("startDate") LocalDate startDate, 
                                         @Param("endDate") LocalDate endDate);
    
    // Find upcoming bookings (check-in date is in the future)
    @Query("SELECT b FROM Booking b WHERE b.checkInDate > :currentDate AND b.status = 'CONFIRMED'")
    List<Booking> findUpcomingBookings(@Param("currentDate") LocalDate currentDate);
    
    // Find current stays (checked-in but not checked-out)
    @Query("SELECT b FROM Booking b WHERE b.status = 'CHECKED_IN'")
    List<Booking> findCurrentStays();
    
    // Count bookings by status
    long countByStatus(Booking.BookingStatus status);
    
    // Find bookings with special requests
    @Query("SELECT b FROM Booking b WHERE b.specialRequests IS NOT NULL AND b.specialRequests != ''")
    List<Booking> findBookingsWithSpecialRequests();
    
    // Find bookings by number of guests
    List<Booking> findByNumberOfGuestsGreaterThanEqual(int minGuests);
    
    // Find bookings for a user with specific status
    List<Booking> findByUserIdAndStatus(Long userId, Booking.BookingStatus status);
}