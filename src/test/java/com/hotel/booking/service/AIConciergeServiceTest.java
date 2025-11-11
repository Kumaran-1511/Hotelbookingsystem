package com.hotel.booking.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class AIConciergeServiceTest {

    @InjectMocks
    private AIConciergeService aiConciergeService;

    @BeforeEach
    void setUp() {
        // Service doesn't have complex setup since it's mostly self-contained
    }

    @Test
    void testProcessGuestQuery_TemperatureIncrease() {
        // Given
        String query = "Can you increase the temperature?";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("temperature") || response.contains("warmer"));
        assertTrue(response.contains("increasing") || response.contains("increase"));
    }

    @Test
    void testProcessGuestQuery_LightingControl() {
        // Given
        String query = "Make the lights brighter";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("light") || response.contains("bright"));
    }

    @Test
    void testProcessGuestQuery_RoomService() {
        // Given
        String query = "I want to order room service";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("room service") || response.contains("menu"));
    }

    @Test
    void testProcessGuestQuery_WiFiInformation() {
        // Given
        String query = "What's the WiFi password?";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("WiFi") || response.contains("password"));
    }

    @Test
    void testProcessGuestQuery_Housekeeping() {
        // Given
        String query = "I need extra towels";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("towel") || response.contains("delivered"));
    }

    @Test
    void testProcessGuestQuery_WakeupCall() {
        // Given
        String query = "Set a wake-up call for 7 AM";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("wake") || response.contains("7:00"));
    }

    @Test
    void testProcessGuestQuery_Greeting() {
        // Given
        String query = "Hello";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("Hello") || response.contains("Hi") || response.contains("Welcome"));
    }

    @Test
    void testProcessGuestQuery_UnknownQuery() {
        // Given
        String query = "What is the meaning of life?";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertTrue(response.contains("understand") || response.contains("help") || response.contains("assist"));
    }

    @Test
    void testLearnAndRetrievePreference() {
        // Given
        String guestId = "guest123";
        String preferenceKey = "favorite_music";
        String preferenceValue = "jazz";

        // When - Learn preference
        aiConciergeService.learnPreference(guestId, preferenceKey, preferenceValue);

        // Then - Retrieve preference
        String retrievedValue = aiConciergeService.getLearnedPreference(guestId, preferenceKey);
        assertEquals(preferenceValue, retrievedValue);
    }

    @Test
    void testGetLearnedPreference_NotExists() {
        // Given
        String guestId = "guest123";
        String preferenceKey = "non_existent";

        // When
        String retrievedValue = aiConciergeService.getLearnedPreference(guestId, preferenceKey);

        // Then
        assertNull(retrievedValue);
    }

    @Test
    void testProcessGuestQuery_WithSpecialCharacters() {
        // Given
        String query = "Can you set the temperature to 22°C?";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertFalse(response.isEmpty());
    }

    @Test
    void testProcessGuestQuery_EmptyQuery() {
        // Given
        String query = "";
        String roomId = "101";
        String guestId = "guest123";

        // When
        String response = aiConciergeService.processGuestQuery(query, roomId, guestId);

        // Then
        assertNotNull(response);
        assertFalse(response.isEmpty());
    }
}
