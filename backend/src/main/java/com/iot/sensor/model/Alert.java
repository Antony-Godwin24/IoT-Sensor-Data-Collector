package com.iot.sensor.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDateTime;

/**
 * Alert document for storing critical sensor readings
 */
@Document(collection = "alerts")

public class Alert {
    
    @Id
    private String id;
    
    @Indexed
    private String userId;
    
    private String sensorDataId;
    
    private SensorType sensorType;
    
    private double value;
    
    private double threshold;
    
    private String message;
    
    @Indexed
    private LocalDateTime timestamp;
    
    private boolean acknowledged;
    
    public Alert() {
    }

    public Alert(String id, String userId, String sensorDataId, SensorType sensorType, double value, double threshold, String message, LocalDateTime timestamp, boolean acknowledged) {
        this.id = id;
        this.userId = userId;
        this.sensorDataId = sensorDataId;
        this.sensorType = sensorType;
        this.value = value;
        this.threshold = threshold;
        this.message = message;
        this.timestamp = timestamp;
        this.acknowledged = acknowledged;
    }

    public Alert(String userId, String sensorDataId, SensorType sensorType, 
                 double value, double threshold, String message) {
        this.userId = userId;
        this.sensorDataId = sensorDataId;
        this.sensorType = sensorType;
        this.value = value;
        this.threshold = threshold;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.acknowledged = false;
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

    public String getSensorDataId() {
        return sensorDataId;
    }

    public void setSensorDataId(String sensorDataId) {
        this.sensorDataId = sensorDataId;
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

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isAcknowledged() {
        return acknowledged;
    }

    public void setAcknowledged(boolean acknowledged) {
        this.acknowledged = acknowledged;
    }
}
