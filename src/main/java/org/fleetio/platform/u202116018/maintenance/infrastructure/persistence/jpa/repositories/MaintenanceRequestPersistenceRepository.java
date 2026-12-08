package org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.repositories;

import org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.entities.MaintenanceRequestPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Provides Spring Data storage for maintenance requests.
 * @author Mel Andree Orellana Rodriguez
 */
public interface MaintenanceRequestPersistenceRepository
        extends JpaRepository<MaintenanceRequestPersistenceEntity, Long> {
}
