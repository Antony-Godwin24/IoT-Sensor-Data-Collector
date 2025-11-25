package com.iot.sensor.service;

import com.iot.sensor.dto.SensorDataDTO.*;
import com.iot.sensor.model.Alert;
import com.iot.sensor.model.SensorData;
import com.iot.sensor.model.Severity;
import com.iot.sensor.repository.AlertRepository;
import com.iot.sensor.repository.SensorDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for sensor data management
 * Handles CRUD operations, peak tracking, and alert generation
 */
@Service
public class SensorDataService {
    
    @Autowired
    private SensorDataRepository sensorDataRepository;
    
    @Autowired
    private AlertRepository alertRepository;
    
    /**
     * Add new sensor data with automatic severity labeling and peak tracking
     */
    public SensorDataResponse addSensorData(String userId, AddSensorDataRequest request) {
        // Create new sensor data
        SensorData sensorData = new SensorData(userId, request.sensorType(), request.value());
        sensorData = sensorDataRepository.save(sensorData);
        
        // Check if this is a peak value for this user
        updatePeakValue(userId, sensorData);
        
        // Generate alert if critical
        if (sensorData.getSeverity() == Severity.CRITICAL) {
            generateAlert(sensorData);
        }
        
        return toResponse(sensorData);
    }
    
    /**
     * Get all sensor data for a user
     */
    public List<SensorDataResponse> getUserSensorData(String userId) {
        return sensorDataRepository.findByUserIdOrderByTimestampDesc(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get sensor data with date range filter
     */
    public List<SensorDataResponse> getUserSensorDataByDateRange(String userId, 
                                                                   LocalDateTime start, 
                                                                   LocalDateTime end) {
        return sensorDataRepository.findByUserIdAndTimestampBetween(userId, start, end)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    
    /**
     * Get peak value for a user
     */
    public SensorDataResponse getUserPeakValue(String userId) {
        return sensorDataRepository.findByUserIdAndIsPeakTrue(userId)
                .map(this::toResponse)
                .orElse(null);
    }
    
    /**
     * Delete sensor data (user can only delete their own)
     */
    public void deleteSensorData(String userId, String dataId) {
        SensorData data = sensorDataRepository.findById(dataId)
                .orElseThrow(() -> new RuntimeException("Sensor data not found"));
        
        if (!data.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized to delete this data");
        }
        
        sensorDataRepository.deleteById(dataId);
    }
    
    /**
     * Get dashboard statistics for a user
     */
    public DashboardStats getUserDashboardStats(String userId) {
        List<SensorData> allData = sensorDataRepository.findByUserId(userId);
        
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
        
        SensorDataResponse peakReading = getUserPeakValue(userId);
        
        return new DashboardStats(
                totalReadings,
                peakReading,
                criticalAlerts,
                highSeverityReadings,
                normalReadings
        );
    }
    
    /**
     * Update peak value for user if current value is higher
     */
    private void updatePeakValue(String userId, SensorData newData) {
        var currentPeak = sensorDataRepository.findByUserIdAndIsPeakTrue(userId);
        
        if (currentPeak.isEmpty() || newData.getValue() > currentPeak.get().getValue()) {
            // Remove old peak flag
            currentPeak.ifPresent(peak -> {
                peak.setIsPeak(false);
                sensorDataRepository.save(peak);
            });
            
            // Set new peak
            newData.setIsPeak(true);
            sensorDataRepository.save(newData);
        }
    }
    
    /**
     * Generate alert for critical sensor reading
     */
    private void generateAlert(SensorData sensorData) {
        String message = String.format(
                "CRITICAL ALERT: %s reading of %.2f%s exceeds critical threshold of %.2f%s",
                sensorData.getSensorType().name(),
                sensorData.getValue(),
                sensorData.getSensorType().getUnit(),
                sensorData.getSensorType().getCriticalThreshold(),
                sensorData.getSensorType().getUnit()
        );
        
        Alert alert = new Alert(
                sensorData.getUserId(),
                sensorData.getId(),
                sensorData.getSensorType(),
                sensorData.getValue(),
                sensorData.getSensorType().getCriticalThreshold(),
                message
        );
        
        alertRepository.save(alert);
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
    
    /**
     * Get user alerts
     */
    public List<Alert> getUserAlerts(String userId) {
        return alertRepository.findByUserIdOrderByTimestampDesc(userId);
    }
}
