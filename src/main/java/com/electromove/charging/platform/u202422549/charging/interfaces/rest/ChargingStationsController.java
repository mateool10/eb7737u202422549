package com.electromove.charging.platform.u202422549.charging.interfaces.rest;

import com.electromove.charging.platform.u202422549.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202422549.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.transform.ChargingStationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller that exposes the charging stations endpoint.
 *
 * @author Jorge Mateo León Naupari
 */
@RestController
@RequestMapping(value = "/api/v1/charging-stations", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Stations", description = "Charging station query endpoints")
public class ChargingStationsController {
    private final ChargingStationQueryService chargingStationQueryService;

    public ChargingStationsController(ChargingStationQueryService chargingStationQueryService) {
        this.chargingStationQueryService = chargingStationQueryService;
    }

    /**
     * Gets all the charging stations with their calculated status.
     *
     * @return the list of {@link ChargingStationResource} with status 200
     */
    @GetMapping
    @Operation(
            summary = "Get all charging stations",
            description = "Returns all the charging stations with their available energy, active session and calculated status.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Charging stations found",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ChargingStationResource.class)))),
            @ApiResponse(responseCode = "500", description = "Unexpected error",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    public ResponseEntity<List<ChargingStationResource>> getAllChargingStations() {
        var chargingStations = chargingStationQueryService.handle(new GetAllChargingStationsQuery());
        var chargingStationResources = chargingStations.stream()
                .map(ChargingStationResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(chargingStationResources);
    }
}
