package org.fleetio.platform.u202116018.fleet.interfaces.acl;

import java.util.Optional;

/**
 * Exposes vehicle existence and preventive maintenance eligibility to other contexts.
 * @author Mel Andree Orellana Rodriguez
 */
public interface FleetContextFacade {
    /**
     * Checks a vehicle's preventive service interval against the proposed odometer reading.
     * @param vehicleId target vehicle identifier
     * @param serviceMileage proposed odometer reading
     * @return whether the interval has been reached, or empty for an unknown vehicle
     */
    Optional<Boolean> isPreventiveMaintenanceDue(long vehicleId, int serviceMileage);
}
