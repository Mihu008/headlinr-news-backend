// UserPreferencesController.java
package com.example.news.controller;

import com.example.news.dto.UserPreferencesDto;
import com.example.news.model.UserPreferences;
import com.example.news.service.UserPreferencesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/preferences")
@CrossOrigin(origins = "http://localhost:5173")
public class UserPreferencesController {

    @Autowired
    private UserPreferencesService userPreferencesService;

    /**
     * Get user preferences
     * GET /api/users/preferences/{userId}
     */
    @GetMapping("/{userId}")
    public ResponseEntity<UserPreferences> getPreferences(@PathVariable Long userId) {
        UserPreferences preferences = userPreferencesService.getPreferences(userId);
        return ResponseEntity.ok(preferences);
    }

    /**
     * Update user preferences
     * PUT /api/users/preferences/{userId}
     */
    @PutMapping("/{userId}")
    public ResponseEntity<UserPreferences> updatePreferences(
            @PathVariable Long userId,
            @RequestBody UserPreferencesDto dto) {
        UserPreferences preferences = userPreferencesService.updatePreferences(userId, dto);
        return ResponseEntity.ok(preferences);
    }

    /**
     * Update language preference
     * PUT /api/users/preferences/{userId}/language
     */
    @PutMapping("/{userId}/language")
    public ResponseEntity<UserPreferences> updateLanguagePreference(
            @PathVariable Long userId,
            @RequestBody UserPreferencesDto dto) {
        UserPreferences preferences = userPreferencesService.updateLanguagePreference(userId, dto.getLanguage());
        return ResponseEntity.ok(preferences);
    }

    /**
     * Update dark mode preference
     * PUT /api/users/preferences/{userId}/dark-mode
     */
    @PutMapping("/{userId}/dark-mode")
    public ResponseEntity<UserPreferences> updateDarkModePreference(
            @PathVariable Long userId,
            @RequestBody UserPreferencesDto dto) {
        UserPreferences preferences = userPreferencesService.updateDarkModePreference(userId, dto.getDarkMode());
        return ResponseEntity.ok(preferences);
    }
}
