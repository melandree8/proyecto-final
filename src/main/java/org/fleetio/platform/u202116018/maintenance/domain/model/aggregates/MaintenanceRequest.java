package org.fleetio.platform.u202116018.maintenance.domain.model.aggregates;

import lombok.Getter;
import org.fleetio.platform.u202116018.maintenance.domain.model.commands.CreateMaintenanceRequestCommand;
import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.MaintenanceType;
import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.RequestedAt;
import org.fleetio.platform.u202116018.shared.domain.model.aggregates.AbstractDomainAggregateRoot;

/**
 * Records a request to service a vehicle at a proposed mileage.
 * @author Mel Andree Orellana Rodriguez
 */
@Getter
public class MaintenanceRequest extends AbstractDomainAggregateRoot<MaintenanceRequest> {
    private final Long id;
    private final Long vehicleId;
    private final int serviceMileage;
    private final MaintenanceType maintenanceType;
    private final RequestedAt requestedAt;

    /**
     * Creates a request from validated input.
     * @param command request data and target vehicle
     */
    public MaintenanceRequest(CreateMaintenanceRequestCommand command) {
        this(null, command.vehicleId(), command.serviceMileage(), command.maintenanceType(),
                new RequestedAt(command.requestedAt()));
    }

    /**
     * Restores a request with its assigned identity.
     * @param id persisted request identifier
     * @param vehicleId target vehicle identifier
     * @param serviceMileage proposed odometer reading
     * @param maintenanceType maintenance category
     * @param requestedAt validated request date and time
     */
    public MaintenanceRequest(Long id, Long vehicleId, Integer serviceMileage,
                              MaintenanceType maintenanceType, RequestedAt requestedAt) {
        if (vehicleId == null || vehicleId <= 0) {
            throw new IllegalArgumentException("Vehicle identifier must be positive.");
        }
        if (serviceMileage == null || serviceMileage < 0) {
            throw new IllegalArgumentException("Service mileage must be non-negative.");
        }
        if (maintenanceType == null || requestedAt == null) {
            throw new IllegalArgumentException("Maintenance type and request time are required.");
        }
        this.id = id;
        this.vehicleId = vehicleId;
        this.serviceMileage = serviceMileage;
        this.maintenanceType = maintenanceType;
        this.requestedAt = requestedAt;
    }
}
