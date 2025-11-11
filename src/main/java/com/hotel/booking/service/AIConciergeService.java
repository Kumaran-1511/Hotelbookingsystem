package com.hotel.booking.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class AIConciergeService {
    
    private final Map<String, String> guestContext = new HashMap<>();
    private final Random random = new Random();
    
    public String processGuestQuery(String query, String roomId, String guestId) {
        // Store guest context for personalized responses
        guestContext.put(guestId + "_last_interaction", query);
        
        String lowerQuery = query.toLowerCase();
        
        // Room Control Commands
        if (lowerQuery.contains("temperature") || lowerQuery.contains("thermostat") || lowerQuery.contains("warm") || lowerQuery.contains("cold")) {
            return handleTemperatureControl(lowerQuery, roomId);
        }
        else if (lowerQuery.contains("light") || lowerQuery.contains("bright") || lowerQuery.contains("dim")) {
            return handleLightingControl(lowerQuery, roomId);
        }
        else if (lowerQuery.contains("curtain") || lowerQuery.contains("blind") || lowerQuery.contains("window")) {
            return handleCurtainControl(lowerQuery, roomId);
        }
        else if (lowerQuery.contains("music") || lowerQuery.contains("play") || lowerQuery.contains("song")) {
            return handleMusicControl(lowerQuery, roomId);
        }
        
        // Service Requests
        else if (lowerQuery.contains("food") || lowerQuery.contains("order") || lowerQuery.contains("menu") || lowerQuery.contains("restaurant")) {
            return handleFoodService(lowerQuery);
        }
        else if (lowerQuery.contains("clean") || lowerQuery.contains("housekeeping") || lowerQuery.contains("towel") || lowerQuery.contains("room service")) {
            return handleHousekeeping(lowerQuery);
        }
        else if (lowerQuery.contains("wake") || lowerQuery.contains("alarm") || lowerQuery.contains("call")) {
            return handleWakeupCall(lowerQuery);
        }
        
        // Information Requests
        else if (lowerQuery.contains("wifi") || lowerQuery.contains("internet") || lowerQuery.contains("password")) {
            return "Our WiFi network is 'Hotel_Guest' and the password is 'Welcome123'. For premium high-speed internet, please contact front desk.";
        }
        else if (lowerQuery.contains("amenity") || lowerQuery.contains("facility") || lowerQuery.contains("gym") || lowerQuery.contains("pool")) {
            return "We have a 24-hour fitness center, indoor swimming pool, spa, and business center. The gym is open 5 AM to 11 PM, and the pool is open 6 AM to 10 PM.";
        }
        else if (lowerQuery.contains("checkout") || lowerQuery.contains("check out")) {
            return "Check-out time is 11:00 AM. Would you like to request a late check-out? I can arrange until 1:00 PM subject to availability.";
        }
        
        // General Assistance
        else if (lowerQuery.contains("hello") || lowerQuery.contains("hi") || lowerQuery.contains("hey")) {
            return getGreeting() + " I'm your AI concierge. I can help with room controls, hotel services, local recommendations, and more. What would you like assistance with?";
        }
        else if (lowerQuery.contains("thank") || lowerQuery.contains("thanks")) {
            return "You're welcome! Is there anything else I can help you with?";
        }
        
        // Default response for unrecognized queries
        return "I understand you're asking about: \"" + query + "\". I can help you with room controls (temperature, lights, music), hotel services, local recommendations, and general information. Could you please rephrase your request?";
    }
    
    private String handleTemperatureControl(String query, String roomId) {
        if (query.contains("increase") || query.contains("warmer") || query.contains("hotter")) {
            return "I'm increasing the room temperature by 2 degrees. The new temperature should feel more comfortable. Would you like me to adjust it further?";
        }
        else if (query.contains("decrease") || query.contains("colder") || query.contains("cooler")) {
            return "I'm decreasing the room temperature by 2 degrees. It should feel more refreshing now. Need any other adjustments?";
        }
        else if (query.contains("set") && (query.contains("22") || query.contains("23") || query.contains("24"))) {
            return "Perfect! I've set the room temperature to " + extractNumber(query) + " degrees Celsius. That's an ideal comfortable temperature.";
        }
        else {
            return "The current room temperature is set to 22°C. I can make it warmer or cooler for you. Just let me know your preference!";
        }
    }
    
    private String handleLightingControl(String query, String roomId) {
        if (query.contains("bright") || query.contains("brighter") || query.contains("more light")) {
            return "I've increased the lighting to 100% for maximum brightness. Perfect for reading or working.";
        }
        else if (query.contains("dim") || query.contains("dimmer") || query.contains("softer")) {
            return "I've dimmed the lights to 30% for a relaxing ambiance. Great for watching TV or relaxing.";
        }
        else if (query.contains("reading")) {
            return "Setting lights to reading mode - optimized brightness for comfortable reading without eye strain.";
        }
        else if (query.contains("night") || query.contains("sleep")) {
            return "Activating night mode with minimal lighting. Perfect for moving around safely while maintaining sleep readiness.";
        }
        else {
            return "I can adjust your room lighting to reading mode, relax mode, sleep mode, or custom brightness. What would you prefer?";
        }
    }
    
    private String handleCurtainControl(String query, String roomId) {
        if (query.contains("open") || query.contains("raise")) {
            return "Opening the curtains to let in natural light. Enjoy the view!";
        }
        else if (query.contains("close") || query.contains("lower")) {
            return "Closing the curtains for privacy and better sleep environment.";
        }
        else {
            return "I can open or close your room curtains. The automatic blackout curtains help with sleep quality and privacy.";
        }
    }
    
    private String handleMusicControl(String query, String roomId) {
        String[] musicTypes = {"relaxing jazz", "classical music", "ambient sounds", "light acoustic", "meditation tones"};
        String music = musicTypes[random.nextInt(musicTypes.length)];
        
        if (query.contains("stop") || query.contains("off")) {
            return "Music stopped. Quiet mode activated.";
        }
        else {
            return "Now playing " + music + " at a comfortable volume. You can ask me to change the genre or adjust volume anytime.";
        }
    }
    
    private String handleFoodService(String query) {
        if (query.contains("breakfast")) {
            return "Our breakfast menu includes continental, American, and healthy options. Service is from 6:30 AM to 10:30 AM. Would you like me to show you the menu or place an order?";
        }
        else if (query.contains("room service") || query.contains("deliver")) {
            return "Room service is available 24/7. Our current specials include grilled salmon and chef's pasta. I can show you the full menu or take your order.";
        }
        else {
            return "We have several dining options: Main restaurant (6:30 AM-10 PM), Sky Lounge (5 PM-1 AM), and 24/7 room service. What type of cuisine are you interested in?";
        }
    }
    
    private String handleHousekeeping(String query) {
        if (query.contains("towel")) {
            return "Fresh towels will be delivered to your room within 10 minutes. Would you like extra pillows as well?";
        }
        else if (query.contains("clean") || query.contains("housekeeping")) {
            return "I've scheduled housekeeping service for your room. They will arrive within 30 minutes. Would you prefer morning or evening service for tomorrow?";
        }
        else {
            return "Housekeeping services are available from 8 AM to 8 PM. I can arrange cleaning, extra amenities, or special requests. What do you need?";
        }
    }
    
    private String handleWakeupCall(String query) {
        if (query.contains("7") || query.contains("seven")) {
            return "Wake-up call set for 7:00 AM with gentle lighting and your preferred morning news channel.";
        }
        else if (query.contains("8") || query.contains("eight")) {
            return "Wake-up call confirmed for 8:00 AM. I'll gradually increase room lighting starting at 7:45 AM for a natural wake-up experience.";
        }
        else {
            return "I can set a wake-up call with gradual lighting and gentle sounds. What time would you like to wake up?";
        }
    }
    
    
    
    private String getGreeting() {
        String[] greetings = {
            "Hello!",
            "Hi there!",
            "Good day!",
            "Welcome!",
            "Greetings!"
        };
        return greetings[random.nextInt(greetings.length)];
    }
    
    private String extractNumber(String text) {
        // Simple number extraction - in real app, use proper NLP
        if (text.contains("22")) return "22";
        if (text.contains("23")) return "23";
        if (text.contains("24")) return "24";
        return "22";
    }
    
    public void learnPreference(String guestId, String preference, String value) {
        guestContext.put(guestId + "_" + preference, value);
    }
    
    public String getLearnedPreference(String guestId, String preference) {
        return guestContext.get(guestId + "_" + preference);
    }
}