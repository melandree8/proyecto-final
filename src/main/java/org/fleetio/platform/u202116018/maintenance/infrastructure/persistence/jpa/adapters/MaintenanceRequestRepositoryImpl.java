package org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.adapters;

import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.maintenance.domain.model.aggregates.MaintenanceRequest;
import org.fleetio.platform.u202116018.maintenance.domain.repositories.MaintenanceRequestRepository;
import org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.assemblers.MaintenanceRequestPersistenceAssembler;
import org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.repositories.MaintenanceRequestPersistenceRepository;
import org.springframework.stereotype.Repository;

/**
 * Implements the maintenance request repository with Spring Data JPA.
 * @author Mel Andree Orellana Rodriguez
 */
@Repository
@RequiredArgsConstructor
public class MaintenanceRequestRepositoryImpl implements MaintenanceRequestRepository {
    private final MaintenanceRequestPersistenceRepository repository;

    @Override
    public MaintenanceRequest save(MaintenanceRequest request) {
        var entity = repository.save(MaintenanceRequestPersistenceAssembler.toEntity(request));
        return MaintenanceRequestPersistenceAssembler.toDomain(entity);
    }
}
