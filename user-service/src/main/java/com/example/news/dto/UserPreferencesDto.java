// UserPreferencesDto.java
package com.example.news.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserPreferencesDto {
    private Long userId;
    private String language;
    private Boolean darkMode;
}
