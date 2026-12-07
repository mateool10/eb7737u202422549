package com.electromove.charging.platform.u202422549.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform.EnergyResourceFromValueObjectAssembler;

/**
 * Assembler to convert a ChargingSession aggregate into a ChargingSessionResource.
 *
 * @author Jorge Mateo León Naupari
 */
public final class ChargingSessionResourceFromEntityAssembler {

    private ChargingSessionResourceFromEntityAssembler() {
    }

    public static ChargingSessionResource toResourceFromEntity(ChargingSession entity) {
        return new ChargingSessionResource(
                entity.getId(),
                entity.getStationId(),
                entity.getVehiclePlate(),
                EnergyResourceFromValueObjectAssembler.toResourceFromValueObject(entity.getRequestedEnergy()),
                entity.getRequestedAt(),
                entity.getSessionStatus().name());
    }
}
