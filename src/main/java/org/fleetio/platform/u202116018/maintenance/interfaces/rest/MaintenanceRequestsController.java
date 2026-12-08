package org.fleetio.platform.u202116018.maintenance.interfaces.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.maintenance.application.commandservices.MaintenanceRequestCommandService;
import org.fleetio.platform.u202116018.maintenance.interfaces.rest.resources.CreateMaintenanceRequestResource;
import org.fleetio.platform.u202116018.maintenance.interfaces.rest.resources.MaintenanceRequestResource;
import org.fleetio.platform.u202116018.maintenance.interfaces.rest.transform.CreateMaintenanceRequestCommandFromResourceAssembler;
import org.fleetio.platform.u202116018.maintenance.interfaces.rest.transform.MaintenanceRequestResourceAssembler;
import org.fleetio.platform.u202116018.shared.application.result.ApplicationError;
import org.fleetio.platform.u202116018.shared.interfaces.rest.transform.ResponseEntityAssembler;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ResourceBundle;

/**
 * Exposes maintenance request creation under the target vehicle.
 * @author Mel Andree Orellana Rodriguez
 */
@RestController
@RequestMapping("/api/v1/vehicles/{vehicleId}/maintenance-requests")
@RequiredArgsConstructor
@Tag(name = "Maintenance requests")
public class MaintenanceRequestsController {
    private static final String MESSAGES = MaintenanceRequestsController.class.getPackageName() + ".MaintenanceMessages";
    private final MaintenanceRequestCommandService commands;

    /**
     * Creates a maintenance request for an existing vehicle.
     * @param vehicleId target vehicle identifier
     * @param resource validated body
     * @return the new request or a localized problem response
     */
    @PostMapping
    @Operation(summary = "Request maintenance for a vehicle")
    @ApiResponse(responseCode = "201", description = "Maintenance request created",
            content = @Content(schema = @Schema(implementation = MaintenanceRequestResource.class)))
    @ApiResponse(responseCode = "400", description = "Invalid maintenance request")
    @ApiResponse(responseCode = "404", description = "Vehicle not found")
    @ApiResponse(responseCode = "409", description = "The preventive service interval has not been reached")
    public ResponseEntity<?> create(@PathVariable("vehicleId") @Positive Long vehicleId,
                                    @Valid @RequestBody CreateMaintenanceRequestResource resource) {
        var command = CreateMaintenanceRequestCommandFromResourceAssembler.toCommand(vehicleId, resource);
        var result = commands.handle(command).mapError(MaintenanceRequestsController::localize);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, MaintenanceRequestResourceAssembler::toResource, HttpStatus.CREATED);
    }

    private static ApplicationError localize(ApplicationError error) {
        if (error.details() == null) {
            return error;
        }
        var messages = ResourceBundle.getBundle(MESSAGES, LocaleContextHolder.getLocale(),
                ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_DEFAULT));
        if (!messages.containsKey(error.details())) {
            return error;
        }
        return new ApplicationError(error.code(), error.message(), messages.getString(error.details()));
    }
}
