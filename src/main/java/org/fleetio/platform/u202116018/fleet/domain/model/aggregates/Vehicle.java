package org.fleetio.platform.u202116018.fleet.domain.model.aggregates;

import lombok.Getter;
import org.fleetio.platform.u202116018.fleet.domain.model.valueobjects.LicensePlate;
import org.fleetio.platform.u202116018.fleet.domain.model.valueobjects.ServiceMetrics;
import org.fleetio.platform.u202116018.shared.domain.model.aggregates.AbstractDomainAggregateRoot;

/**
 * Represents a fleet vehicle and its recorded maintenance baseline.
 * @author Mel Andree Orellana Rodriguez
 */
@Getter
public class Vehicle extends AbstractDomainAggregateRoot<Vehicle> {
    private final Long id;
    private final LicensePlate licensePlate;
    private final String model;
    private final int currentMileage;
    private final ServiceMetrics serviceMetrics;
    private final Long version;

    /**
     * Creates a vehicle with its latest odometer reading and service record.
     * @param licensePlate registered license plate
     * @param model vehicle model
     * @param currentMileage latest odometer reading
     * @param serviceMetrics latest maintenance information
     */
    public Vehicle(String licensePlate, String model, int currentMileage, ServiceMetrics serviceMetrics) {
        this(null, licensePlate, model, currentMileage, serviceMetrics, null);
    }

    /**
     * Restores a vehicle with its database identity and version.
     * @param id vehicle identifier
     * @param licensePlate registered license plate
     * @param model vehicle model
     * @param currentMileage latest odometer reading
     * @param serviceMetrics latest maintenance information
     * @param version optimistic locking version
     */
    public Vehicle(Long id, String licensePlate, String model, int currentMileage,
                   ServiceMetrics serviceMetrics, Long version) {
        if (model == null || model.isBlank() || model.length() > 255) {
            throw new IllegalArgumentException("Vehicle model must contain between 1 and 255 characters.");
        }
        if (serviceMetrics == null || currentMileage < serviceMetrics.lastServiceMileage()) {
            throw new IllegalArgumentException("Vehicle mileage cannot precede its last service mileage.");
        }
        this.id = id;
        this.licensePlate = new LicensePlate(licensePlate);
        this.model = model;
        this.currentMileage = currentMileage;
        this.serviceMetrics = serviceMetrics;
        this.version = version;
    }

    /**
     * Checks whether the proposed mileage has reached the preventive service interval.
     * @param serviceMileage proposed odometer reading at service
     * @return whether preventive service is due
     */
    public boolean isPreventiveMaintenanceDue(int serviceMileage) {
        return (long) serviceMileage - serviceMetrics.lastServiceMileage() >= serviceMetrics.serviceInterval();
    }
}
