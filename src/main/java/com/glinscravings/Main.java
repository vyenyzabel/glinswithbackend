package com.glinscravings;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Glins Cravings - Main Application Entry Point
 *
 * Start this class to launch the backend server on port 8081.
 * Uses H2 in-memory database by default (see application.properties).
 * Switch to MySQL by running with --spring.profiles.active=mysql.
 *
 * Default admin account is hardcoded:
 *   Username: admin
 *   Password: 1234
 */
@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        System.out.println("==============================================");
        System.out.println("  Glins Cravings Backend is RUNNING!");
        System.out.println("  API available at: http://localhost:8081/api");
        System.out.println("  Default login: admin / 1234");
        System.out.println("  H2 console: http://localhost:8081/h2-console");
        System.out.println("==============================================");
    }
}