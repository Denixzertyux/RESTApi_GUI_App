package com.example.demo;

import org.springframework.context.annotation.Configuration;

/**
 * MongoConfig - MongoDB Configuration
 * 
 * Spring Boot will automatically configure MongoDB connection using:
 * 1. Environment variable: SPRING_DATA_MONGODB_URI
 * 2. application.properties: spring.data.mongodb.uri
 * 
 * This class is kept for future custom MongoDB configuration if needed.
 * Currently, Spring Boot auto-configuration handles everything via application.properties.
 */
@Configuration
public class MongoConfig {
    // Spring Boot auto-configures MongoDB from application.properties
    // No custom beans needed unless you require specific MongoDB configuration
}