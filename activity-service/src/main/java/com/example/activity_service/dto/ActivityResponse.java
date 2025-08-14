package com.example.activity_service.dto;

import com.example.activity_service.model.ActivityType;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class ActivityResponse {
    private String id;
    private String userId;
    private ActivityType activityType;
    private Float duration;
    private Float caloriesBurned;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;
    private Map<String, Object> additionalMetrics;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
