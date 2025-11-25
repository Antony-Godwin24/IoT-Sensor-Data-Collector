package com.iot.sensor.controller;

import com.iot.sensor.dto.AuthenticationDTO.MessageResponse;
import com.iot.sensor.dto.SensorDataDTO.*;
import com.iot.sensor.model.Alert;
import com.iot.sensor.service.SensorDataService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Sensor data controller for authenticated users
 * All endpoints require JWT authentication
 */
@RestController
@RequestMapping("/api/sensor")
@CrossOrigin(origins = "*")
public class SensorDataController {
    
    @Autowired
    private SensorDataService sensorDataService;
    
    /**
     * Add new sensor data
     * POST /api/sensor/data
     */
    @PostMapping("/data")
    public ResponseEntity<?> addSensorData(@Valid @RequestBody AddSensorDataRequest request,
                                            Authentication authentication) {
        try {
            String username = authentication.getName();
            // In a real app, we'd get userId from username, but for simplicity using username as userId
            SensorDataResponse response = sensorDataService.addSensorData(username, request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get user's sensor data
     * GET /api/sensor/data
     */
    @GetMapping("/data")
    public ResponseEntity<?> getUserSensorData(Authentication authentication,
                                                @RequestParam(required = false) 
                                                @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) 
                                                LocalDateTime startDate,
                                                @RequestParam(required = false) 
                                                @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) 
                                                LocalDateTime endDate) {
        try {
            String username = authentication.getName();
            
            List<SensorDataResponse> data;
            if (startDate != null && endDate != null) {
                data = sensorDataService.getUserSensorDataByDateRange(username, startDate, endDate);
            } else {
                data = sensorDataService.getUserSensorData(username);
            }
            
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get user's peak value
     * GET /api/sensor/data/peak
     */
    @GetMapping("/data/peak")
    public ResponseEntity<?> getUserPeakValue(Authentication authentication) {
        try {
            String username = authentication.getName();
            SensorDataResponse peak = sensorDataService.getUserPeakValue(username);
            return ResponseEntity.ok(peak);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Delete sensor data
     * DELETE /api/sensor/data/{id}
     */
    @DeleteMapping("/data/{id}")
    public ResponseEntity<?> deleteSensorData(@PathVariable String id,
                                               Authentication authentication) {
        try {
            String username = authentication.getName();
            sensorDataService.deleteSensorData(username, id);
            return ResponseEntity.ok(new MessageResponse("Data deleted successfully", true));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get dashboard statistics
     * GET /api/sensor/dashboard
     */
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboardStats(Authentication authentication) {
        try {
            String username = authentication.getName();
            DashboardStats stats = sensorDataService.getUserDashboardStats(username);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
    
    /**
     * Get user alerts
     * GET /api/sensor/alerts
     */
    @GetMapping("/alerts")
    public ResponseEntity<?> getUserAlerts(Authentication authentication) {
        try {
            String username = authentication.getName();
            List<Alert> alerts = sensorDataService.getUserAlerts(username);
            return ResponseEntity.ok(alerts);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new MessageResponse(e.getMessage(), false));
        }
    }
}
