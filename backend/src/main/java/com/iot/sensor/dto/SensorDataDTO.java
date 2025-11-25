package com.iot.sensor.dto;

import com.iot.sensor.model.SensorType;
import com.iot.sensor.model.Severity;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

/**
 * DTOs for sensor data operations using Java 25 records
 */

public class SensorDataDTO {
    
    /**
     * Request to add new sensor data
     */
    public record AddSensorDataRequest(
            @NotNull(message = "Sensor type is required")
            SensorType sensorType,
            
            @NotNull(message = "Value is required")
            Double value
    ) {}
    
    /**
     * Sensor data response
     */
    public record SensorDataResponse(
            String id,
            String userId,
            SensorType sensorType,
            double value,
            LocalDateTime timestamp,
            Severity severity,
            boolean isPeak
    ) {}
    
    /**
     * Dashboard statistics response
     */
    public record DashboardStats(
            long totalReadings,
            SensorDataResponse peakReading,
            long criticalAlerts,
            long highSeverityReadings,
            long normalReadings
    ) {}
    
    /**
     * Admin dashboard statistics
     */
    public record AdminDashboardStats(
            long totalUsers,
            long totalReadings,
            long criticalAlerts,
            SensorDataResponse globalPeakReading,
            long highSeverityReadings,
            long normalReadings
    ) {}
}
