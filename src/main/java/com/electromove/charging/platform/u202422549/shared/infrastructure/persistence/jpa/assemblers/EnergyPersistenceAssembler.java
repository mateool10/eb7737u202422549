package com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.assemblers;

import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.embeddables.EnergyPersistenceEmbeddable;

/**
 * Assembler between the Energy value object and its persistence embeddable.
 *
 * @author Jorge Mateo León Naupari
 */
public final class EnergyPersistenceAssembler {

    private EnergyPersistenceAssembler() {
    }

    public static Energy toDomainFromPersistence(EnergyPersistenceEmbeddable embeddable) {
        if (embeddable == null) return null;
        return new Energy(embeddable.getAmount(), embeddable.getUnit());
    }

    public static EnergyPersistenceEmbeddable toPersistenceFromDomain(Energy energy) {
        if (energy == null) return null;
        return new EnergyPersistenceEmbeddable(energy.amount(), energy.unit());
    }
}
