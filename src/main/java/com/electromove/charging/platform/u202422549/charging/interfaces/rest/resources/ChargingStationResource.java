package com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202422549.shared.interfaces.rest.resources.EnergyResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Resource returned with the information of a charging station and its calculated status.
 *
 * @author Jorge Mateo León Naupari
 */
@Schema(name = "ChargingStationResponse", description = "Charging station with its calculated status")
public record ChargingStationResource(
        @Schema(description = "Charging station identifier", example = "1")
        Long id,

        @Schema(description = "Station code", example = "EM-200001")
        String stationCode,

        @Schema(description = "Location code", example = "LIM01")
        String locationCode,

        @Schema(description = "Energy available for new reservations")
        EnergyResource availableEnergy,

        @Schema(description = "Active session identifier, null when the connector is free", example = "1", nullable = true)
        Long activeSessionId,

        @Schema(description = "Calculated station status", example = "UNAVAILABLE", allowableValues = {"AVAILABLE", "UNAVAILABLE"})
        String stationStatus
) {
}
