package com.hotel.booking.service;

import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class VoiceRecognitionService {
    
    private final List<String> wakeWords = Arrays.asList("hey concierge", "hello concierge", "okay concierge");
    
    public boolean isWakeWordDetected(String audioText) {
        String lowerText = audioText.toLowerCase();
        return wakeWords.stream().anyMatch(lowerText::contains);
    }
    
    public String processVoiceCommand(String voiceInput) {
        String cleanedInput = voiceInput.toLowerCase().trim();
        
        // Remove wake words if present
        for (String wakeWord : wakeWords) {
            cleanedInput = cleanedInput.replace(wakeWord, "").trim();
        }
        
        return cleanedInput;
    }
    
    public String getVoiceResponse(String textInput) {
        // Convert text response to more natural speech pattern
        return textInput.replace("I'm", "I am")
                       .replace("I've", "I have")
                       .replace("you're", "you are");
    }
}