package com.hotel.booking.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;

@Configuration
public class DatabaseConfig {
    
    private static final Logger logger = LoggerFactory.getLogger(DatabaseConfig.class);
    
    @PostConstruct
    public void init() {
        logger.info("🎯 ===========================================");
        logger.info("🎯   DATABASE CONFIGURATION INITIALIZED");
        logger.info("🎯 ===========================================");
        logger.info("🗄️  Database Type: H2 In-Memory Database");
        logger.info("🔗 JDBC URL: jdbc:h2:mem:hoteldb");
        logger.info("👤 Username: sa");
        logger.info("🔑 Password: [empty]");
        logger.info("🌐 H2 Console: http://localhost:8080/h2-console");
        logger.info("📊 Expected Tables: rooms, users, bookings");
        logger.info("🎯 ===========================================");
        
        displayConnectionHelp();
    }
    
    private void displayConnectionHelp() {
        logger.info("💡 H2 DATABASE CONNECTION HELP:");
        logger.info("💡 1. Open: http://localhost:8080/h2-console");
        logger.info("💡 2. JDBC URL: jdbc:h2:mem:hoteldb");
        logger.info("💡 3. Username: sa");
        logger.info("💡 4. Password: [leave empty]");
        logger.info("💡 5. Test queries:");
        logger.info("💡    SELECT * FROM ROOMS;");
        logger.info("💡    SELECT * FROM USERS;");
        logger.info("💡    SELECT * FROM BOOKINGS;");
    }
}