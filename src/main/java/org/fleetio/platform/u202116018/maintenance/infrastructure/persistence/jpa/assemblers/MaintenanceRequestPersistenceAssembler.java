package org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.assemblers;

import org.fleetio.platform.u202116018.maintenance.domain.model.aggregates.MaintenanceRequest;
import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.RequestedAt;
import org.fleetio.platform.u202116018.maintenance.infrastructure.persistence.jpa.entities.MaintenanceRequestPersistenceEntity;

/**
 * Maps the maintenance request domain aggregate to and from JPA.
 * @author Mel Andree Orellana Rodriguez
 */
public final class MaintenanceRequestPersistenceAssembler {
    private MaintenanceRequestPersistenceAssembler() {}

    /**
     * Builds a new persistence entity.
     * @param request maintenance request awaiting insertion
     * @return request entity
     */
    public static MaintenanceRequestPersistenceEntity toEntity(MaintenanceRequest request) {
        var entity = new MaintenanceRequestPersistenceEntity();
        entity.setVehicleId(request.getVehicleId());
        entity.setServiceMileage(request.getServiceMileage());
        entity.setMaintenanceType(request.getMaintenanceType());
        entity.setRequestedAt(request.getRequestedAt().value());
        return entity;
    }

    /**
     * Restores a request with its persisted identifier.
     * @param entity stored maintenance request
     * @return restored request aggregate
     */
    public static MaintenanceRequest toDomain(MaintenanceRequestPersistenceEntity entity) {
        return new MaintenanceRequest(entity.getId(), entity.getVehicleId(), entity.getServiceMileage(),
                entity.getMaintenanceType(), new RequestedAt(entity.getRequestedAt()));
    }
}
