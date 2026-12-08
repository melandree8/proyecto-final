package org.fleetio.platform.u202116018.maintenance.domain.repositories;

import org.fleetio.platform.u202116018.maintenance.domain.model.aggregates.MaintenanceRequest;

/**
 * Defines persistence for newly requested maintenance.
 * @author Mel Andree Orellana Rodriguez
 */
public interface MaintenanceRequestRepository {
    /**
     * Stores a maintenance request.
     * @param request new request
     * @return persisted request with its generated identifier
     */
    MaintenanceRequest save(MaintenanceRequest request);
}
