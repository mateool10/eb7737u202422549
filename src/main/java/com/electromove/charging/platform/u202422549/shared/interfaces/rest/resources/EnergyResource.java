package com.electromove.charging.platform.u202422549.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/**
 * Resource that represents an energy amount with its unit.
 *
 * @author Jorge Mateo León Naupari
 */
@Schema(name = "Energy", description = "Energy amount with its unit")
public record EnergyResource(
        @NotNull(message = "{validation.not-null}")
        @Positive(message = "{validation.positive}")
        @Schema(description = "Energy amount, at most two decimals", example = "25.50")
        BigDecimal amount,

        @NotBlank(message = "{validation.not-blank}")
        @Schema(description = "Energy unit", example = "KWH", allowableValues = {"KWH", "WH"})
        String unit
) {
}
