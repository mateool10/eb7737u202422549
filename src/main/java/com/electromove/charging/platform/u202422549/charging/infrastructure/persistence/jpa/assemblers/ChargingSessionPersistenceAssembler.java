package com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.entities.ChargingSessionPersistenceEntity;
import com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.assemblers.EnergyPersistenceAssembler;

/**
 * Assembler between the charging session aggregate and its persistence entity.
 *
 * @author Jorge Mateo León Naupari
 */
public final class ChargingSessionPersistenceAssembler {

    private ChargingSessionPersistenceAssembler() {
    }

    public static ChargingSession toDomainFromPersistence(ChargingSessionPersistenceEntity entity) {
        if (entity == null) return null;
        return new ChargingSession(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                EnergyPersistenceAssembler.toDomainFromPersistence(entity.getRequestedEnergy()),
                entity.getSessionStatus(),
                entity.getRequestedAt());
    }

    public static ChargingSessionPersistenceEntity toPersistenceFromDomain(ChargingSession chargingSession) {
        var entity = new ChargingSessionPersistenceEntity();
        entity.setId(chargingSession.getId());
        entity.setStationId(chargingSession.getStationId());
        entity.setVehiclePlate(chargingSession.getVehiclePlate());
        entity.setRequestedEnergy(EnergyPersistenceAssembler.toPersistenceFromDomain(chargingSession.getRequestedEnergy()));
        entity.setSessionStatus(chargingSession.getSessionStatus());
        entity.setRequestedAt(chargingSession.getRequestedAt());
        return entity;
    }
}
