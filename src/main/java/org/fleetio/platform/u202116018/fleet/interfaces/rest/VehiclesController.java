package org.fleetio.platform.u202116018.fleet.interfaces.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.fleetio.platform.u202116018.fleet.application.queryservices.VehicleQueryService;
import org.fleetio.platform.u202116018.fleet.domain.model.queries.GetAllVehicleQuery;
import org.fleetio.platform.u202116018.fleet.interfaces.rest.resources.VehicleResource;
import org.fleetio.platform.u202116018.fleet.interfaces.rest.transform.VehicleResourceAssembler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Exposes the fleet listing endpoint.
 * @author Mel Andree Orellana Rodriguez
 */
@RestController
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
@Tag(name = "Vehicles")
public class VehiclesController {
    private final VehicleQueryService queries;

    /**
     * Lists fleet vehicles in identifier order.
     * @return vehicle resources with their service information
     */
    @GetMapping
    @Operation(summary = "List fleet vehicles")
    @ApiResponse(responseCode = "200", description = "Fleet vehicles returned")
    public List<VehicleResource> getAll() {
        return queries.handle(new GetAllVehicleQuery()).stream()
                .map(VehicleResourceAssembler::toResource)
                .toList();
    }
}
