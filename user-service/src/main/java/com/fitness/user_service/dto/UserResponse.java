package com.fitness.user_service.dto;

import lombok.Data;

import java.time.LocalDateTime;


// dto = Data Transfer Object
// below Fields will be returned as Response
@Data
public class UserResponse {

    private String id;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
