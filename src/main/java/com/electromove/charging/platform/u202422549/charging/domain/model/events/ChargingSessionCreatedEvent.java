package com.electromove.charging.platform.u202422549.charging.domain.model.events;

import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.Energy;

import java.time.LocalDateTime;

/**
 * Domain event published when a charging session is registered, before the transaction is committed.
 *
 * @author Jorge Mateo León Naupari
 */
public record ChargingSessionCreatedEvent(Long stationId, Long sessionId, Energy requestedEnergy,
                                          LocalDateTime requestedAt) {
}
