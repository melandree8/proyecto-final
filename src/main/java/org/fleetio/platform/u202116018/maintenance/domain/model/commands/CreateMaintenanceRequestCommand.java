package org.fleetio.platform.u202116018.maintenance.domain.model.commands;

import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.MaintenanceType;
import java.time.LocalDateTime;

/**
 * Carries the data needed to request maintenance for a vehicle.
 * @param vehicleId target vehicle identifier
 * @param serviceMileage proposed service odometer reading
 * @param maintenanceType category of maintenance requested
 * @param requestedAt local date and time of the request
 * @author Mel Andree Orellana Rodriguez
 */
public record CreateMaintenanceRequestCommand(
        Long vehicleId, Integer serviceMileage, MaintenanceType maintenanceType, LocalDateTime requestedAt) {
}
