package org.fleetio.platform.u202116018.maintenance.interfaces.rest.resources;

import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.MaintenanceType;

import java.time.LocalDateTime;

/**
 * Represents a persisted maintenance request returned by the API.
 * @param id generated request identifier
 * @param vehicleId vehicle receiving the service
 * @param serviceMileage proposed service odometer reading
 * @param maintenanceType category of maintenance requested
 * @param requestedAt local date and time of the request
 * @author Mel Andree Orellana Rodriguez
 */
public record MaintenanceRequestResource(
        Long id, Long vehicleId, int serviceMileage, MaintenanceType maintenanceType, LocalDateTime requestedAt) {
}
