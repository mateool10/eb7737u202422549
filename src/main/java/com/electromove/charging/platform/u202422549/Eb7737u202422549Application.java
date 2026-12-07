package com.electromove.charging.platform.u202422549;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Entry point of the ElectroMove Charging Platform application.
 *
 * @author Jorge Mateo León Naupari
 */
@EnableJpaAuditing
@SpringBootApplication
public class Eb7737u202422549Application {

    /**
     * Starts the Spring Boot application.
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(Eb7737u202422549Application.class, args);
    }

}
