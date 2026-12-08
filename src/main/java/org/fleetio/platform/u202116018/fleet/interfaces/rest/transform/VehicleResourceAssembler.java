package org.fleetio.platform.u202116018.fleet.interfaces.rest.transform;

import org.fleetio.platform.u202116018.fleet.domain.model.aggregates.Vehicle;
import org.fleetio.platform.u202116018.fleet.interfaces.rest.resources.VehicleResource;

/**
 * Projects the vehicle and its service metrics into the fleet response.
 * @author Mel Andree Orellana Rodriguez
 */
public final class VehicleResourceAssembler {
    private VehicleResourceAssembler() {}

    /**
     * Builds the response for a persisted vehicle.
     * @param vehicle vehicle aggregate
     * @return public vehicle resource
     */
    public static VehicleResource toResource(Vehicle vehicle) {
        var metrics = vehicle.getServiceMetrics();
        return new VehicleResource(vehicle.getId(), vehicle.getLicensePlate().value(), vehicle.getModel(),
                vehicle.getCurrentMileage(), metrics.lastMaintenanceDate(), metrics.lastServiceMileage(),
                metrics.serviceInterval(), metrics.conditionScore());
    }
}
