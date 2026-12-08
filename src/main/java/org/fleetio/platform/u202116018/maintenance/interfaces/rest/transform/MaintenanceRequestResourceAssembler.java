package org.fleetio.platform.u202116018.maintenance.interfaces.rest.transform;

import org.fleetio.platform.u202116018.maintenance.domain.model.aggregates.MaintenanceRequest;
import org.fleetio.platform.u202116018.maintenance.interfaces.rest.resources.MaintenanceRequestResource;

/**
 * Maps a persisted maintenance request into its REST response.
 * @author Mel Andree Orellana Rodriguez
 */
public final class MaintenanceRequestResourceAssembler {
    private MaintenanceRequestResourceAssembler() {}

    /**
     * Projects a saved maintenance request.
     * @param request persisted request aggregate
     * @return public response resource
     */
    public static MaintenanceRequestResource toResource(MaintenanceRequest request) {
        return new MaintenanceRequestResource(request.getId(), request.getVehicleId(), request.getServiceMileage(),
                request.getMaintenanceType(), request.getRequestedAt().value());
    }
}
