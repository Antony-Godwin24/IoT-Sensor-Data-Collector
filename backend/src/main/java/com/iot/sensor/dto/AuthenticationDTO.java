package com.iot.sensor.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTOs for authentication using Java 25 records
 * Records provide immutable data carriers with automatic getters, equals, hashCode, and toString
 */

public class AuthenticationDTO {
    
    /**
     * Login request DTO
     */
    public record LoginRequest(
            @NotBlank(message = "Username is required")
            String username,
            
            @NotBlank(message = "Password is required")
            String password
    ) {}
    
    /**
     * Registration request DTO
     */
    public record RegisterRequest(
            @NotBlank(message = "Username is required")
            @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
            String username,
            
            @NotBlank(message = "Email is required")
            @Email(message = "Email must be valid")
            String email,
            
            @NotBlank(message = "Password is required")
            @Size(min = 6, message = "Password must be at least 6 characters")
            String password,
            
            @NotBlank(message = "Role is required")
            String role // "USER" or "ADMIN"
    ) {}
    
    /**
     * Authentication response DTO
     */
    public record AuthResponse(
            String token,
            String refreshToken,
            String username,
            String email,
            String role,
            String message
    ) {}
    
    /**
     * Token refresh request DTO
     */
    public record TokenRefreshRequest(
            @NotBlank(message = "Refresh token is required")
            String refreshToken
    ) {}
    
    /**
     * Generic response DTO
     */
    public record MessageResponse(
            String message,
            boolean success
    ) {}
}
