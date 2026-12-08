package org.fleetio.platform.u202116018.fleet.domain.model.valueobjects;

import java.time.LocalDate;

/**
 * Holds the last service details and the preventive maintenance interval.
 * @param lastMaintenanceDate date of the last completed service
 * @param lastServiceMileage odometer reading at the last service
 * @param serviceInterval mileage interval between preventive services
 * @param conditionScore vehicle condition on a scale from zero to one hundred
 * @author Mel Andree Orellana Rodriguez
 */
public record ServiceMetrics(
        LocalDate lastMaintenanceDate, long lastServiceMileage, int serviceInterval, int conditionScore) {
    public ServiceMetrics {
        if (lastMaintenanceDate == null || lastServiceMileage < 0 || serviceInterval <= 0
                || conditionScore < 0 || conditionScore > 100) {
            throw new IllegalArgumentException("Invalid vehicle service metrics.");
        }
    }
}
