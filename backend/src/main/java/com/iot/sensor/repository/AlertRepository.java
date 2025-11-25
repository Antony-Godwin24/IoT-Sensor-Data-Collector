package com.iot.sensor.repository;

import com.iot.sensor.model.Alert;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * MongoDB repository for Alert documents
 */
@Repository
public interface AlertRepository extends MongoRepository<Alert, String> {
    
    List<Alert> findByUserIdOrderByTimestampDesc(String userId);
    
    List<Alert> findByAcknowledgedFalseOrderByTimestampDesc();
    
    long countByUserIdAndAcknowledgedFalse(String userId);
}
