package com.hotel.booking.controller;

import com.hotel.booking.entity.User;
import com.hotel.booking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/profile")
    public String userProfile(@RequestParam(required = false) String email, Model model) {
        if (email != null) {
            Optional<User> user = userService.getUserByEmail(email);
            if (user.isPresent()) {
                model.addAttribute("user", user.get());
            } else {
                model.addAttribute("error", "User not found with email: " + email);
            }
        }
        model.addAttribute("pageTitle", "User Profile");
        return "user-profile";
    }
    
    @PostMapping("/create")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody Map<String, String> userData) {
        try {
            String firstName = userData.get("firstName");
            String lastName = userData.get("lastName");
            String email = userData.get("email");
            String password = userData.get("password");
            String phoneNumber = userData.get("phoneNumber");
            
            if (firstName == null || lastName == null || email == null || password == null) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "Missing required fields: firstName, lastName, email, password"
                ));
            }
            
            User user = userService.createUser(firstName, lastName, email, password, phoneNumber);
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "userId", user.getId(),
                "message", "User created successfully"
            ));
            
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", e.getMessage()
            ));
        }
    }
    
    @GetMapping("/{userId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getUser(@PathVariable Long userId) {
        try {
            Optional<User> user = userService.getUserById(userId);
            if (user.isPresent()) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "user", user.get()
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "error", "User not found with ID: " + userId
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", e.getMessage()
            ));
        }
    }
    
    @PostMapping("/{userId}/preferences")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updatePreferences(
            @PathVariable Long userId,
            @RequestBody Map<String, String> preferences) {
        
        try {
            String temperature = preferences.get("preferredTemperature");
            String lighting = preferences.get("lightingPreference");
            String music = preferences.get("musicPreference");
            String voiceControl = preferences.get("voiceControlEnabled");
            
            User user = userService.updateUserPreferences(
                userId, 
                temperature != null ? Float.parseFloat(temperature) : null,
                lighting,
                music,
                voiceControl != null ? Boolean.parseBoolean(voiceControl) : null
            );
            
            return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Preferences updated successfully",
                "user", user
            ));
            
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", e.getMessage()
            ));
        }
    }
    
    @GetMapping("/list")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        try {
            return ResponseEntity.ok(Map.of(
                "success", true,
                "users", userService.getAllUsers()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "error", e.getMessage()
            ));
        }
    }
}