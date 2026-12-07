package com.electromove.charging.platform.u202422549.shared.interfaces.rest.transform;

import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202422549.shared.interfaces.rest.resources.EnergyResource;

/**
 * Assembler to convert an Energy value object into an EnergyResource.
 *
 * @author Jorge Mateo León Naupari
 */
public final class EnergyResourceFromValueObjectAssembler {

    private EnergyResourceFromValueObjectAssembler() {
    }

    public static EnergyResource toResourceFromValueObject(Energy energy) {
        if (energy == null) return null;
        return new EnergyResource(energy.amount(), energy.unit().name());
    }
}
