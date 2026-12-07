package com.electromove.charging.platform.u202422549.charging.interfaces.rest;

import com.electromove.charging.platform.u202422549.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.transform.ChargingSessionResourceFromEntityAssembler;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.transform.RegisterChargingSessionCommandFromResourceAssembler;
import com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller that exposes the charging sessions endpoint.
 *
 * @author Jorge Mateo León Naupari
 */
@RestController
@RequestMapping(value = "/api/v1/charging-sessions", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Charging Sessions", description = "Charging session registration endpoints")
public class ChargingSessionsController {
    private final ChargingSessionCommandService chargingSessionCommandService;
    private final ResponseEntityAssembler responseEntityAssembler;

    public ChargingSessionsController(ChargingSessionCommandService chargingSessionCommandService,
                                      ResponseEntityAssembler responseEntityAssembler) {
        this.chargingSessionCommandService = chargingSessionCommandService;
        this.responseEntityAssembler = responseEntityAssembler;
    }

    /**
     * Registers a charging session that reserves energy and the connector of a station.
     * The response is returned only after the transaction is committed.
     *
     * @param resource the {@link CreateChargingSessionResource} with the session data
     * @return the created {@link ChargingSessionResource} with status 201, or the error with its status
     */
    @PostMapping
    @Operation(
            summary = "Register a charging session",
            description = "Registers a PENDING charging session, discounts the requested energy from the station and occupies its connector in a single transaction.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Charging session registered",
                    content = @Content(schema = @Schema(implementation = ChargingSessionResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid data, including a future date or a non positive energy",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "404", description = "Charging station not found",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Charging station unavailable or concurrent update conflict",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "422", description = "Energy unit mismatch or insufficient available energy",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    public ResponseEntity<?> registerChargingSession(@Valid @RequestBody CreateChargingSessionResource resource) {
        var registerChargingSessionCommand = RegisterChargingSessionCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = chargingSessionCommandService.handle(registerChargingSessionCommand);
        return responseEntityAssembler.toResponseEntityFromResult(
                result,
                ChargingSessionResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED
        );
    }
}
