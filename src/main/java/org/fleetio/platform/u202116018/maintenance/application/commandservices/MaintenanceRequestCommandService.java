package org.fleetio.platform.u202116018.maintenance.application.commandservices;

import org.fleetio.platform.u202116018.maintenance.domain.model.aggregates.MaintenanceRequest;
import org.fleetio.platform.u202116018.maintenance.domain.model.commands.CreateMaintenanceRequestCommand;
import org.fleetio.platform.u202116018.shared.application.result.ApplicationError;
import org.fleetio.platform.u202116018.shared.application.result.Result;

/**
 * Defines the maintenance request creation use case.
 * @author Mel Andree Orellana Rodriguez
 */
public interface MaintenanceRequestCommandService {
    /**
     * Validates the vehicle and stores the maintenance request.
     * @param command request data with its target vehicle
     * @return the persisted request or a vehicle eligibility error
     */
    Result<MaintenanceRequest, ApplicationError> handle(CreateMaintenanceRequestCommand command);
}
