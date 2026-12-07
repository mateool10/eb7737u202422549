package com.electromove.charging.platform.u202422549.charging.application.commands;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Command to register a charging session.
 *
 * @author Jorge Mateo León Naupari
 */
public record RegisterChargingSessionCommand(Long stationId,
                                             String vehiclePlate,
                                             BigDecimal requestedEnergyAmount,
                                             String requestedEnergyUnit,
                                             LocalDateTime requestedAt) {
}
