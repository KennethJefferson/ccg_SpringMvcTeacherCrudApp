package com.example.thymeleaftutorial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot Main Application Entry Point
 *
 * This is the main class that bootstraps the Spring Boot application.
 * The @SpringBootApplication annotation enables:
 * - Auto-configuration
 * - Component scanning
 * - Configuration properties
 *
 * Spring Boot will auto-configure Thymeleaf templates when the
 * spring-boot-starter-thymeleaf dependency is included in pom.xml.
 *
 * Templates are located in: src/main/resources/templates/
 * Static resources (CSS, JS, images) are in: src/main/resources/static/
 */
@SpringBootApplication
public class ThymeleafTutorialApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThymeleafTutorialApplication.class, args);
    }

}
