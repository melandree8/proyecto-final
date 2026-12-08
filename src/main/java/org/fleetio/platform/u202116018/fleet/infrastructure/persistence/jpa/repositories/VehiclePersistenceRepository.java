package org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.repositories;

import org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.entities.VehiclePersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Provides database access for vehicle records.
 * @author Mel Andree Orellana Rodriguez
 */
public interface VehiclePersistenceRepository extends JpaRepository<VehiclePersistenceEntity, Long> {
    boolean existsByLicensePlate(String licensePlate);
}
