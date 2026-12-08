package org.fleetio.platform.u202116018.maintenance.interfaces.rest.transform;

import org.fleetio.platform.u202116018.maintenance.domain.model.commands.CreateMaintenanceRequestCommand;
import org.fleetio.platform.u202116018.maintenance.interfaces.rest.resources.CreateMaintenanceRequestResource;

/**
 * Combines the route's vehicle identifier and the supplied maintenance details.
 * @author Mel Andree Orellana Rodriguez
 */
public final class CreateMaintenanceRequestCommandFromResourceAssembler {
    private CreateMaintenanceRequestCommandFromResourceAssembler() {}

    /**
     * Builds the command for the maintenance request use case.
     * @param vehicleId target vehicle identifier
     * @param resource validated request body
     * @return command for the service
     */
    public static CreateMaintenanceRequestCommand toCommand(
            Long vehicleId, CreateMaintenanceRequestResource resource) {
        return new CreateMaintenanceRequestCommand(vehicleId, resource.serviceMileage(),
                resource.maintenanceType(), resource.requestedAt());
    }
}
