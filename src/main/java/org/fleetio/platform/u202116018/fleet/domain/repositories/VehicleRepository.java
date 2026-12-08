package org.fleetio.platform.u202116018.fleet.domain.repositories;

import org.fleetio.platform.u202116018.fleet.domain.model.aggregates.Vehicle;
import org.fleetio.platform.u202116018.fleet.domain.model.valueobjects.LicensePlate;

import java.util.List;
import java.util.Optional;

/**
 * Defines storage and lookups for fleet vehicles.
 * @author Mel Andree Orellana Rodriguez
 */
public interface VehicleRepository {
    Optional<Vehicle> findById(long id);
    List<Vehicle> findAll();
    boolean existsByLicensePlate(LicensePlate licensePlate);
    Vehicle save(Vehicle vehicle);
}
