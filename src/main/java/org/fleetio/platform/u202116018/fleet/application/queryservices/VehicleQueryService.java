package org.fleetio.platform.u202116018.fleet.application.queryservices;

import org.fleetio.platform.u202116018.fleet.domain.model.aggregates.Vehicle;
import org.fleetio.platform.u202116018.fleet.domain.model.queries.GetAllVehicleQuery;
import org.fleetio.platform.u202116018.fleet.domain.model.queries.GetVehicleByIdQuery;

import java.util.List;
import java.util.Optional;

/**
 * Defines the read operations of the fleet context.
 * @author Mel Andree Orellana Rodriguez
 */
public interface VehicleQueryService {
    /**
     * Lists the registered fleet.
     * @param query request for all vehicles
     * @return persisted vehicles
     */
    List<Vehicle> handle(GetAllVehicleQuery query);

    /**
     * Fetches a vehicle for an internal consumer.
     * @param query target vehicle identity
     * @return the matching vehicle when present
     */
    Optional<Vehicle> handle(GetVehicleByIdQuery query);
}
