package org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.assemblers;

import org.fleetio.platform.u202116018.fleet.domain.model.aggregates.Vehicle;
import org.fleetio.platform.u202116018.fleet.domain.model.valueobjects.ServiceMetrics;
import org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.embeddables.ServiceMetricsEmbeddable;
import org.fleetio.platform.u202116018.fleet.infrastructure.persistence.jpa.entities.VehiclePersistenceEntity;

/**
 * Maps vehicle domain state to and from the audited JPA entity.
 * @author Mel Andree Orellana Rodriguez
 */
public final class VehiclePersistenceAssembler {
    private VehiclePersistenceAssembler() {}

    /**
     * Restores a vehicle and its service measurements.
     * @param entity persisted vehicle row
     * @return restored vehicle aggregate
     */
    public static Vehicle toDomain(VehiclePersistenceEntity entity) {
        var metrics = entity.getServiceMetrics();
        return new Vehicle(entity.getId(), entity.getLicensePlate(), entity.getModel(), entity.getCurrentMileage(),
                new ServiceMetrics(metrics.getLastMaintenanceDate(), metrics.getLastServiceMileage(),
                        metrics.getServiceInterval(), metrics.getConditionScore()), entity.getVersion());
    }

    /**
     * Copies domain state into a persistence entity and preserves its audit fields.
     * @param vehicle aggregate supplying the state
     * @param entity row receiving the state
     */
    public static void copyState(Vehicle vehicle, VehiclePersistenceEntity entity) {
        var metrics = vehicle.getServiceMetrics();
        entity.setLicensePlate(vehicle.getLicensePlate().value());
        entity.setModel(vehicle.getModel());
        entity.setCurrentMileage(vehicle.getCurrentMileage());
        entity.setServiceMetrics(new ServiceMetricsEmbeddable(metrics.lastMaintenanceDate(),
                metrics.lastServiceMileage(), metrics.serviceInterval(), metrics.conditionScore()));
    }
}
