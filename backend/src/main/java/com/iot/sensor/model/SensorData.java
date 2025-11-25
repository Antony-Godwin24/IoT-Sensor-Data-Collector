package com.iot.sensor.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDateTime;

/**
 * SensorData document for MongoDB storage
 * Optimized for time-series data with user association
 */
@Document(collection = "sensorData")

public class SensorData {
    
    @Id
    private String id;
    
    @Indexed
    private String userId;
    
    private SensorType sensorType;
    
    private double value;
    
    @Indexed
    private LocalDateTime timestamp;
    
    private Severity severity;
    
    @Indexed
    private boolean isPeak; // Marks the highest value for this user and sensor type
    
    public SensorData() {
    }

    public SensorData(String id, String userId, SensorType sensorType, double value, LocalDateTime timestamp, Severity severity, boolean isPeak) {
        this.id = id;
        this.userId = userId;
        this.sensorType = sensorType;
        this.value = value;
        this.timestamp = timestamp;
        this.severity = severity;
        this.isPeak = isPeak;
    }

    public SensorData(String userId, SensorType sensorType, double value) {
        this.userId = userId;
        this.sensorType = sensorType;
        this.value = value;
        this.timestamp = LocalDateTime.now();
        this.severity = sensorType.calculateSeverity(value);
        this.isPeak = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public SensorType getSensorType() {
        return sensorType;
    }

    public void setSensorType(SensorType sensorType) {
        this.sensorType = sensorType;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public boolean isPeak() {
        return isPeak;
    }

    public void setIsPeak(boolean isPeak) {
        this.isPeak = isPeak;
    }
}
