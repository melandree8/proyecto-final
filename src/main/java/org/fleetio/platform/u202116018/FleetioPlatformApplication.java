package org.fleetio.platform.u202116018;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Bootstrap class for the Fleetio Platform application.
 *
 * <p>Initializes Spring Boot auto-configuration and JPA auditing infrastructure.</p>
 */
@EnableJpaAuditing
@SpringBootApplication
public class FleetioPlatformApplication {
    public static void main(String[] args) {
        SpringApplication.run(FleetioPlatformApplication.class, args);
    }
}
