package com.electromove.charging.platform.u202422549.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202422549.charging.application.commands.RegisterChargingSessionCommand;
import com.electromove.charging.platform.u202422549.charging.interfaces.rest.resources.CreateChargingSessionResource;

/**
 * Assembler to convert a CreateChargingSessionResource into a RegisterChargingSessionCommand.
 *
 * @author Jorge Mateo León Naupari
 */
public final class RegisterChargingSessionCommandFromResourceAssembler {

    private RegisterChargingSessionCommandFromResourceAssembler() {
    }

    public static RegisterChargingSessionCommand toCommandFromResource(CreateChargingSessionResource resource) {
        return new RegisterChargingSessionCommand(
                resource.stationId(),
                resource.vehiclePlate(),
                resource.requestedEnergy().amount(),
                resource.requestedEnergy().unit(),
                resource.requestedAt());
    }
}
