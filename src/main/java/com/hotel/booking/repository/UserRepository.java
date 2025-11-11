package com.hotel.booking.repository;

import com.hotel.booking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Find user by email
    Optional<User> findByEmail(String email);
    
    // Check if user exists by email
    boolean existsByEmail(String email);
    
    // Find users by role
    List<User> findByRole(User.UserRole role);
    
    // Find users by voice control preference
    List<User> findByVoiceControlEnabledTrue();
    
    // Search users by name (case insensitive)
    @Query("SELECT u FROM User u WHERE LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<User> findByNameContainingIgnoreCase(@Param("name") String name);
    
    // Find users created after a specific date
    List<User> findByCreatedAtAfter(java.time.LocalDateTime date);
    
    // Count users by role
    long countByRole(User.UserRole role);
    
    // Find users with specific temperature preference range
    @Query("SELECT u FROM User u WHERE u.preferredTemperature BETWEEN :minTemp AND :maxTemp")
    List<User> findByPreferredTemperatureBetween(@Param("minTemp") Float minTemp, @Param("maxTemp") Float maxTemp);
    
    // Find users by music preference
    List<User> findByMusicPreference(String musicPreference);
    
    // Find users by lighting preference
    List<User> findByLightingPreference(String lightingPreference);
}