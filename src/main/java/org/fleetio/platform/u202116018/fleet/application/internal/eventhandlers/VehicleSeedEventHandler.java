package org.fleetio.platform.u202116018.fleet.application.internal.eventhandlers;

import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.fleet.domain.model.aggregates.Vehicle;
import org.fleetio.platform.u202116018.fleet.domain.model.valueobjects.LicensePlate;
import org.fleetio.platform.u202116018.fleet.domain.model.valueobjects.ServiceMetrics;
import org.fleetio.platform.u202116018.fleet.domain.repositories.VehicleRepository;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Loads the README's example vehicle for local development.
 * @author Mel Andree Orellana Rodriguez
 */
@Component
@Profile("dev")
@RequiredArgsConstructor
public class VehicleSeedEventHandler {
    private final VehicleRepository vehicles;

    /** Inserts the example only when its license plate has not been registered. */
    @EventListener(ApplicationStartedEvent.class)
    public void seed() {
        var plate = new LicensePlate("KLM-284");
        if (vehicles.existsByLicensePlate(plate)) {
            return;
        }
        var metrics = new ServiceMetrics(LocalDate.of(2026, 9, 20), 54_000, 8_000, 82);
        try {
            vehicles.save(new Vehicle(plate.value(), "Toyota Hilux", 62_000, metrics));
        } catch (DataIntegrityViolationException exception) {
            if (!vehicles.existsByLicensePlate(plate)) {
                throw exception;
            }
        }
    }
}
