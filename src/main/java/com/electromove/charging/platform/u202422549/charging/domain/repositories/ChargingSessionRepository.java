package com.electromove.charging.platform.u202422549.charging.domain.repositories;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingSession;

/**
 * Charging session repository port of the domain layer.
 *
 * @author Jorge Mateo León Naupari
 */
public interface ChargingSessionRepository {

    ChargingSession save(ChargingSession chargingSession);
}
