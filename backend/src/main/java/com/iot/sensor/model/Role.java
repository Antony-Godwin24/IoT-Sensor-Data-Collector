package com.iot.sensor.model;

/**
 * Sealed interface for user roles using Java 25 sealed classes feature
 * Restricts role types to only USER and ADMIN
 */
public sealed interface Role permits Role.User, Role.Admin {
    
    String name();
    
    record User() implements Role {
        @Override
        public String name() {
            return "USER";
        }
    }
    
    record Admin() implements Role {
        @Override
        public String name() {
            return "ADMIN";
        }
    }
    
    static Role fromString(String role) {
        return switch (role.toUpperCase()) {
            case "USER" -> new User();
            case "ADMIN" -> new Admin();
            default -> throw new IllegalArgumentException("Unknown role: " + role);
        };
    }
}
