package com.example.activity_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;


@Data                               // to create boilerplate code setters and getters
@Document(collection = "activities")  // for mongodb
@Builder                // parametrized constructor but order of arguments can be changed
@AllArgsConstructor     // parametrized constructor
@NoArgsConstructor      // no parameter constructor
public class Activity {
    @Id
    private String id;
    private String userId;
    private ActivityType activityType;
    private Float duration;
    private Float caloriesBurned;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;

    @Field("metrics")
    private Map<String, Object> additionalMetrics;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;
}
