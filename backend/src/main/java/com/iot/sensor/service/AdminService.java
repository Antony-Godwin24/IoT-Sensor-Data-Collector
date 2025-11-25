package com.iot.sensor.service;

import com.iot.sensor.dto.SensorDataDTO.*;
import com.iot.sensor.model.Alert;
import com.iot.sensor.model.SensorData;
import com.iot.sensor.model.Severity;
import com.iot.sensor.model.User;
import com.iot.sensor.repository.AlertRepository;
import com.iot.sensor.repository.SensorDataRepository;
import com.iot.sensor.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Admin service for system-wide operations
 */
@Service
public class AdminService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private SensorDataRepository sensorDataRepository;
    
    @Autowired
    private AlertRepository alertRepository;
    
    /**
     * Get all users
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    /**
     * Get all sensor data from all users
     */
    public List<SensorDataResponse> getAllSensorData() {
        return sensorDataRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get global peak value across all users
     */
    public SensorDataResponse getGlobalPeakValue() {
        return sensorDataRepository.findFirstByOrderByValueDesc()
                .map(this::toResponse)
                .orElse(null);
    }
    
    /**
     * Delete any sensor data (admin privilege)
     */
    public void deleteSensorData(String dataId) {
        sensorDataRepository.deleteById(dataId);
    }
    
    /**
     * Get system-wide dashboard statistics
     */
    public AdminDashboardStats getAdminDashboardStats() {
        long totalUsers = userRepository.count();
        List<SensorData> allData = sensorDataRepository.findAll();
        
        long totalReadings = allData.size();
        long criticalAlerts = allData.stream()
                .filter(d -> d.getSeverity() == Severity.CRITICAL)
                .count();
        long highSeverityReadings = allData.stream()
                .filter(d -> d.getSeverity() == Severity.HIGH)
                .count();
        long normalReadings = allData.stream()
                .filter(d -> d.getSeverity() == Severity.NORMAL)
                .count();
        
        SensorDataResponse globalPeak = getGlobalPeakValue();
        
        return new AdminDashboardStats(
                totalUsers,
                totalReadings,
                criticalAlerts,
                globalPeak,
                highSeverityReadings,
                normalReadings
        );
    }
    
    /**
     * Get all alerts
     */
    public List<Alert> getAllAlerts() {
        return alertRepository.findAll();
    }
    
    /**
     * Convert SensorData to response DTO
     */
    private SensorDataResponse toResponse(SensorData data) {
        return new SensorDataResponse(
                data.getId(),
                data.getUserId(),
                data.getSensorType(),
                data.getValue(),
                data.getTimestamp(),
                data.getSeverity(),
                data.isPeak()
        );
    }
}
