package com.culinaryapp.platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

/**
 * Main entry point for TastyHub - Culinary Management Application.
 * This application provides a comprehensive platform for managing culinary products,
 * customer interactions, and administrative operations.
 * 
 * @author Manish Singh Chouhan
 * @version 2.0
 * @since 2026
 */
@SpringBootApplication(exclude = SecurityAutoConfiguration.class)
public class CulinaryManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(CulinaryManagementApplication.class, args);
        System.out.println("========================================");
        System.out.println("🍽️  TastyHub Platform Started");
        System.out.println("Application is ready to serve requests");
        System.out.println("========================================");
    }
}
