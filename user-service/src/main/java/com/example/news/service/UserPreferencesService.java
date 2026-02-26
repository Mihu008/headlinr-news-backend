// UserPreferencesService.java
package com.example.news.service;

import com.example.news.dto.UserPreferencesDto;
import com.example.news.model.UserPreferences;
import com.example.news.repository.UserPreferencesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserPreferencesService {

    @Autowired
    private UserPreferencesRepository userPreferencesRepository;

    public UserPreferences getPreferences(Long userId) {
        return userPreferencesRepository.findByUserId(userId)
                .orElseGet(() -> {
                    // Create default preferences for new users
                    UserPreferences preferences = new UserPreferences();
                    preferences.setUserId(userId);
                    preferences.setLanguage("english");
                    preferences.setDarkMode(false);
                    preferences.setCreatedAt(LocalDateTime.now());
                    return userPreferencesRepository.save(preferences);
                });
    }

    public UserPreferences updatePreferences(Long userId, UserPreferencesDto dto) {
        UserPreferences preferences = userPreferencesRepository.findByUserId(userId)
                .orElse(new UserPreferences());

        preferences.setUserId(userId);

        if (dto.getLanguage() != null) {
            preferences.setLanguage(dto.getLanguage());
        }

        if (dto.getDarkMode() != null) {
            preferences.setDarkMode(dto.getDarkMode());
        }

        preferences.setUpdatedAt(LocalDateTime.now());
        return userPreferencesRepository.save(preferences);
    }

    public UserPreferences updateLanguagePreference(Long userId, String language) {
        UserPreferences preferences = userPreferencesRepository.findByUserId(userId)
                .orElse(new UserPreferences());

        preferences.setUserId(userId);
        preferences.setLanguage(language);
        preferences.setUpdatedAt(LocalDateTime.now());

        return userPreferencesRepository.save(preferences);
    }

    public UserPreferences updateDarkModePreference(Long userId, Boolean darkMode) {
        UserPreferences preferences = userPreferencesRepository.findByUserId(userId)
                .orElse(new UserPreferences());

        preferences.setUserId(userId);
        preferences.setDarkMode(darkMode);
        preferences.setUpdatedAt(LocalDateTime.now());

        return userPreferencesRepository.save(preferences);
    }
}
