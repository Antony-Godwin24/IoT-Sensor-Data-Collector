package com.iot.sensor.repository;

import com.iot.sensor.model.SensorData;
import com.iot.sensor.model.SensorType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * MongoDB repository for SensorData documents
 */
@Repository
public interface SensorDataRepository extends MongoRepository<SensorData, String> {
    
    List<SensorData> findByUserId(String userId);
    
    List<SensorData> findByUserIdOrderByTimestampDesc(String userId);
    
    List<SensorData> findByUserIdAndTimestampBetween(String userId, LocalDateTime start, LocalDateTime end);
    
    Optional<SensorData> findByUserIdAndIsPeakTrue(String userId);
    
    Optional<SensorData> findFirstByOrderByValueDesc();
    
    List<SensorData> findByUserIdAndSensorType(String userId, SensorType sensorType);
    
    long countByUserId(String userId);
}
