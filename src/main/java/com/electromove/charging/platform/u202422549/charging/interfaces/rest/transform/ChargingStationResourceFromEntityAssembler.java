package com.electromove.charging.platform.u202422549.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform.EnergyResourceFromValueObjectAssembler;

/**
 * Assembler to convert a ChargingStation aggregate into a ChargingStationResource.
 *
 * @author Jorge Mateo León Naupari
 */
public final class ChargingStationResourceFromEntityAssembler {

    private ChargingStationResourceFromEntityAssembler() {
    }

    public static ChargingStationResource toResourceFromEntity(ChargingStation entity) {
        return new ChargingStationResource(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                EnergyResourceFromValueObjectAssembler.toResourceFromValueObject(entity.getAvailableEnergy()),
                entity.getActiveSessionId(),
                entity.getStationStatus().name());
    }
}
