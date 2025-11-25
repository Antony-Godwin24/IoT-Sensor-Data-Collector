package com.iot.sensor.controller;

import com.iot.sensor.dto.AuthenticationDTO.MessageResponse;
import com.iot.sensor.dto.SensorDataDTO.*;
import com.iot.sensor.model.Alert;
import com.iot.sensor.model.User;
import com.iot.sensor.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Admin controller for system-wide operations
 * All endpoints require ADMIN role
 */
@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
@PreAuthorize("hasAuthority('ADMIN')")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    /**
     * Get all users
     * GET /api/admin/users
     */
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        try {
            List<User> users = adminService.getAllUsers();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get all sensor data from all users
     * GET /api/admin/sensor/data
     */
    @GetMapping("/sensor/data")
    public ResponseEntity<?> getAllSensorData() {
        try {
            List<SensorDataResponse> data = adminService.getAllSensorData();
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get global peak value
     * GET /api/admin/sensor/data/peak
     */
    @GetMapping("/sensor/data/peak")
    public ResponseEntity<?> getGlobalPeakValue() {
        try {
            SensorDataResponse peak = adminService.getGlobalPeakValue();
            return ResponseEntity.ok(peak);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Delete any sensor data (admin privilege)
     * DELETE /api/admin/sensor/data/{id}
     */
    @DeleteMapping("/sensor/data/{id}")
    public ResponseEntity<?> deleteSensorData(@PathVariable String id) {
        try {
            adminService.deleteSensorData(id);
            return ResponseEntity.ok(new MessageResponse("Data deleted successfully", true));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get admin dashboard statistics
     * GET /api/admin/dashboard
     */
    @GetMapping("/dashboard")
    public ResponseEntity<?> getAdminDashboardStats() {
        try {
            AdminDashboardStats stats = adminService.getAdminDashboardStats();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get all alerts
     * GET /api/admin/alerts
     */
    @GetMapping("/alerts")
    public ResponseEntity<?> getAllAlerts() {
        try {
            List<Alert> alerts = adminService.getAllAlerts();
            return ResponseEntity.ok(alerts);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
}
