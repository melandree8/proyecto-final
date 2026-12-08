package org.fleetio.platform.u202116018.maintenance.application.internal.commandservices;

import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.fleet.interfaces.acl.FleetContextFacade;
import org.fleetio.platform.u202116018.maintenance.application.commandservices.MaintenanceRequestCommandService;
import org.fleetio.platform.u202116018.maintenance.domain.model.aggregates.MaintenanceRequest;
import org.fleetio.platform.u202116018.maintenance.domain.model.commands.CreateMaintenanceRequestCommand;
import org.fleetio.platform.u202116018.maintenance.domain.model.valueobjects.MaintenanceType;
import org.fleetio.platform.u202116018.maintenance.domain.repositories.MaintenanceRequestRepository;
import org.fleetio.platform.u202116018.shared.application.result.ApplicationError;
import org.fleetio.platform.u202116018.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Persists requests for vehicles accepted by the fleet context.
 * @author Mel Andree Orellana Rodriguez
 */
@Service
@RequiredArgsConstructor
public class MaintenanceRequestCommandServiceImpl implements MaintenanceRequestCommandService {
    private final FleetContextFacade fleet;
    private final MaintenanceRequestRepository requests;

    @Override
    @Transactional
    public Result<MaintenanceRequest, ApplicationError> handle(CreateMaintenanceRequestCommand command) {
        var request = new MaintenanceRequest(command);
        var due = fleet.isPreventiveMaintenanceDue(request.getVehicleId(), request.getServiceMileage());
        if (due.isEmpty()) {
            return Result.failure(ApplicationError.notFound("Vehicle", request.getVehicleId().toString()));
        }
        if (request.getMaintenanceType() == MaintenanceType.PREVENTIVE && !due.get()) {
            return Result.failure(ApplicationError.conflict(
                    "MaintenanceRequest", "business.vehicle.maintenance-not-required"));
        }
        return Result.success(requests.save(request));
    }
}
