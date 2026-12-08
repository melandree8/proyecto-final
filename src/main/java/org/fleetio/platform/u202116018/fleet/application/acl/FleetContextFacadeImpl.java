package org.fleetio.platform.u202116018.fleet.application.acl;

import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.fleet.application.queryservices.VehicleQueryService;
import org.fleetio.platform.u202116018.fleet.domain.model.queries.GetVehicleByIdQuery;
import org.fleetio.platform.u202116018.fleet.interfaces.acl.FleetContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Adapts an internal fleet query for maintenance consumers.
 * @author Mel Andree Orellana Rodriguez
 */
@Service
@RequiredArgsConstructor
public class FleetContextFacadeImpl implements FleetContextFacade {
    private final VehicleQueryService queries;

    @Override
    public Optional<Boolean> isPreventiveMaintenanceDue(long vehicleId, int serviceMileage) {
        return queries.handle(new GetVehicleByIdQuery(vehicleId))
                .map(vehicle -> vehicle.isPreventiveMaintenanceDue(serviceMileage));
    }
}
