package com.iot.sensor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

/**
 * Main application class for IoT Sensor Data Collector
 * Uses Java 25 features and Spring Boot 3.3.5
 */
@SpringBootApplication
@EnableMongoAuditing
public class SensorDataCollectorApplication {

    public static void main(String[] args) {
        SpringApplication.run(SensorDataCollectorApplication.class, args);
        System.out.println("""
            
            ╔═══════════════════════════════════════════════════════════╗
            ║   IoT Sensor Data Collector - Backend Started            ║
            ║   Java Version: %s                                    ║
            ║   Server: http://localhost:8080                           ║
            ║   MongoDB: mongodb://localhost:27017/iot_sensor_db        ║
            ╚═══════════════════════════════════════════════════════════╝
            """.formatted(System.getProperty("java.version")));
    }
}
