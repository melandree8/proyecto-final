package org.fleetio.platform.u202116018.fleet.application.internal.queryservices;

import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.fleet.application.queryservices.VehicleQueryService;
import org.fleetio.platform.u202116018.fleet.domain.model.aggregates.Vehicle;
import org.fleetio.platform.u202116018.fleet.domain.model.queries.GetAllVehicleQuery;
import org.fleetio.platform.u202116018.fleet.domain.model.queries.GetVehicleByIdQuery;
import org.fleetio.platform.u202116018.fleet.domain.repositories.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Handles read-only queries against the fleet repository.
 * @author Mel Andree Orellana Rodriguez
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VehicleQueryServiceImpl implements VehicleQueryService {
    private final VehicleRepository repository;

    @Override
    public List<Vehicle> handle(GetAllVehicleQuery query) {
        return repository.findAll();
    }

    @Override
    public Optional<Vehicle> handle(GetVehicleByIdQuery query) {
        return repository.findById(query.vehicleId());
    }
}
