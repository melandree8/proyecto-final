package org.fleetio.platform.u202116018.maintenance.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.MaintenanceType;

import java.time.LocalDateTime;

/**
 * Carries the maintenance details supplied in a request body.
 * @param serviceMileage proposed service odometer reading
 * @param maintenanceType category of maintenance requested
 * @param requestedAt local date and time of the request
 * @author Mel Andree Orellana Rodriguez
 */
public record CreateMaintenanceRequestResource(
        @NotNull @PositiveOrZero Integer serviceMileage,
        @NotNull MaintenanceType maintenanceType,
        @NotNull @PastOrPresent
        @Schema(type = "string", example = "2026-10-01T09:30:00",
                description = "ISO-8601 local date and time")
        LocalDateTime requestedAt) {
}
