package com.iot.sensor.model;

/**
 * Enum for sensor types with associated thresholds
 * Uses Java 25 enhanced enum features
 */
public enum SensorType {
    TEMPERATURE("°C", 35.0, 100.0),
    HUMIDITY("%", 70.0, 90.0),
    MOTION("units", 50.0, 100.0),
    CUSTOM("units", 50.0, 100.0);
    
    private final String unit;
    private final double highThreshold;
    private final double criticalThreshold;
    
    SensorType(String unit, double highThreshold, double criticalThreshold) {
        this.unit = unit;
        this.highThreshold = highThreshold;
        this.criticalThreshold = criticalThreshold;
    }
    
    public String getUnit() {
        return unit;
    }
    
    public double getHighThreshold() {
        return highThreshold;
    }
    
    public double getCriticalThreshold() {
        return criticalThreshold;
    }
    
    /**
     * Determine severity based on value using pattern matching
     */
    public Severity calculateSeverity(double value) {
        if (value >= criticalThreshold) {
            return Severity.CRITICAL;
        } else if (value >= highThreshold) {
            return Severity.HIGH;
        } else {
            return Severity.NORMAL;
        }
    }
}
