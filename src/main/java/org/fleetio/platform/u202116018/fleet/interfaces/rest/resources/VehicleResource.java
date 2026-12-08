package org.fleetio.platform.u202116018.fleet.interfaces.rest.resources;

import java.time.LocalDate;

/**
 * Represents the odometer and service information returned for a fleet vehicle.
 * @param id vehicle identifier
 * @param licensePlate registered license plate
 * @param model vehicle model
 * @param currentMileage latest odometer reading
 * @param lastMaintenanceDate date of the last completed service
 * @param lastServiceMileage odometer reading at the last completed service
 * @param serviceInterval mileage interval between preventive services
 * @param conditionScore vehicle condition score
 * @author Mel Andree Orellana Rodriguez
 */
public record VehicleResource(
        Long id, String licensePlate, String model, int currentMileage, LocalDate lastMaintenanceDate,
        long lastServiceMileage, int serviceInterval, int conditionScore) {
}
