package com.fitness.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

// dto = Data Transfer Object
// below Fields will be required in request body
@Data
public class RegisterRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Email format is incorrect")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must have atleast 6 characters")
    private String password;

    @NotBlank(message = "First Name is required")
    private String firstName;

    private String lastName;
}
