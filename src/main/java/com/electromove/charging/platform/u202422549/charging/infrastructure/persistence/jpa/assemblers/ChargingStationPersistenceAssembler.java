package com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.assemblers.EnergyPersistenceAssembler;

/**
 * Assembler between the charging station aggregate and its persistence entity.
 *
 * @author Jorge Mateo León Naupari
 */
public final class ChargingStationPersistenceAssembler {

    private ChargingStationPersistenceAssembler() {
    }

    public static ChargingStation toDomainFromPersistence(ChargingStationPersistenceEntity entity) {
        if (entity == null) return null;
        return new ChargingStation(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                EnergyPersistenceAssembler.toDomainFromPersistence(entity.getAvailableEnergy()),
                entity.getActiveSessionId(),
                entity.getVersion());
    }

    public static ChargingStationPersistenceEntity toPersistenceFromDomain(ChargingStation chargingStation) {
        var entity = new ChargingStationPersistenceEntity();
        entity.setId(chargingStation.getId());
        entity.setStationCode(chargingStation.getStationCode());
        entity.setLocationCode(chargingStation.getLocationCode());
        entity.setAvailableEnergy(EnergyPersistenceAssembler.toPersistenceFromDomain(chargingStation.getAvailableEnergy()));
        entity.setActiveSessionId(chargingStation.getActiveSessionId());
        entity.setVersion(chargingStation.getVersion());
        return entity;
    }
}
