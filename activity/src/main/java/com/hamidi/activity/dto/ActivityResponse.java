package com.hamidi.activity.dto;

import com.hamidi.activity.model.ActivityType;

import java.time.LocalDateTime;
import java.util.Map;

public record ActivityResponse(
        String id,
        String userId,
        ActivityType type,
        Integer duration,
        Integer caloriesBurned,
        LocalDateTime startTime,
        Map<String, Object> additionalMatrics,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
