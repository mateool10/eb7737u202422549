package com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202422549.shared.interfaces.rest.resources.EnergyResource;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * Resource returned with the information of a registered charging session.
 *
 * @author Jorge Mateo León Naupari
 */
@Schema(name = "ChargingSessionResponse", description = "Registered charging session")
public record ChargingSessionResource(
        @Schema(description = "Charging session identifier", example = "1")
        Long id,

        @Schema(description = "Charging station identifier", example = "1")
        Long stationId,

        @Schema(description = "Vehicle plate", example = "ABC123")
        String vehiclePlate,

        @Schema(description = "Requested energy")
        EnergyResource requestedEnergy,

        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(description = "Request date and time", example = "2026-12-01 07:00:00", type = "string")
        LocalDateTime requestedAt,

        @Schema(description = "Session status", example = "PENDING")
        String sessionStatus
) {
}
