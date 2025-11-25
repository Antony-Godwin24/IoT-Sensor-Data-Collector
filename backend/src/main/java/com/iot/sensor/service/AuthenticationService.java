package com.iot.sensor.service;

import com.iot.sensor.dto.AuthenticationDTO.*;
import com.iot.sensor.model.User;
import com.iot.sensor.repository.UserRepository;
import com.iot.sensor.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
    
/**
 * Authentication service for user registration and login
 * Uses bcrypt for password hashing and JWT for token generation
 */
@Service
public class AuthenticationService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    /**
     * Register new user with bcrypt password hashing
     */
    public AuthResponse register(RegisterRequest request) {
        // Check if username already exists
        if (userRepository.existsByUsername(request.username())) {
            throw new RuntimeException("Username already exists");
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("Email already exists");
        }
        
        // Validate role
        if (!request.role().equals("USER") && !request.role().equals("ADMIN")) {
            throw new RuntimeException("Invalid role. Must be USER or ADMIN");
        }
        
        // Create new user with bcrypt hashed password
        User user = new User(
                request.username(),
                request.email(),
                passwordEncoder.encode(request.password()), // bcrypt hashing
                request.role()
        );
        
        userRepository.save(user);
        
        // Generate JWT tokens
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername(), user.getRole());
        
        return new AuthResponse(
                token,
                refreshToken,
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                "User registered successfully"
        );
    }
    
    /**
     * Login user and generate JWT tokens
     */
    public AuthResponse login(LoginRequest request) {
        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        
        // Get user details
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Generate JWT tokens
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername(), user.getRole());
        
        return new AuthResponse(
                token,
                refreshToken,
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                "Login successful"
        );
    }
    
    /**
     * Refresh JWT token
     */
    public AuthResponse refreshToken(TokenRefreshRequest request) {
        String username = jwtUtil.extractUsername(request.refreshToken());
        String role = jwtUtil.extractRole(request.refreshToken());
        
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (jwtUtil.validateToken(request.refreshToken(), username)) {
            String newToken = jwtUtil.generateToken(username, role);
            String newRefreshToken = jwtUtil.generateRefreshToken(username, role);
            
            return new AuthResponse(
                    newToken,
                    newRefreshToken,
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole(),
                    "Token refreshed successfully"
            );
        } else {
            throw new RuntimeException("Invalid refresh token");
        }
    }
}
