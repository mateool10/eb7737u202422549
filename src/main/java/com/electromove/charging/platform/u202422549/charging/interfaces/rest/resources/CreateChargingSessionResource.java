package com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202422549.shared.interfaces.rest.resources.EnergyResource;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

/**
 * Resource with the data to register a charging session.
 *
 * @author Jorge Mateo León Naupari
 */
@Schema(name = "CreateChargingSessionRequest", description = "Request payload to register a charging session")
public record CreateChargingSessionResource(
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        @Schema(description = "Charging station identifier", example = "1")
        Long stationId,

        @NotBlank(message = "{validation.not-blank}")
        @Pattern(regexp = "^[A-Z]{3}\\d{3}$", message = "{validation.vehicle-plate}")
        @Schema(description = "Vehicle plate with 3 uppercase letters and 3 digits", example = "ABC123")
        String vehiclePlate,

        @NotNull(message = "{validation.not-null}")
        @Valid
        @Schema(description = "Requested energy, the amount must be greater than zero")
        EnergyResource requestedEnergy,

        @NotNull(message = "{validation.not-null}")
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        @Schema(description = "Request date and time, not after the current time in America/Lima",
                example = "2026-12-01 07:00:00", type = "string")
        LocalDateTime requestedAt
) {
}
