package com.electromove.charging.platform.u202422549.charging.domain.repositories;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;

/**
 * Charging station repository port of the domain layer.
 *
 * @author Jorge Mateo León Naupari
 */
public interface ChargingStationRepository {

    Optional<ChargingStation> findById(Long id);

    List<ChargingStation> findAll();

    ChargingStation save(ChargingStation chargingStation);

    long count();
}
