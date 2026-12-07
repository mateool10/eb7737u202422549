package com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.embeddables.EnergyPersistenceEmbeddable;
import com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * JPA persistence entity for charging stations, with optimistic locking.
 *
 * @author Jorge Mateo León Naupari
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "charging_stations")
public class ChargingStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_energy_unit", nullable = false, length = 10))})
    private EnergyPersistenceEmbeddable availableEnergy;

    private Long activeSessionId;

    @Version
    private Long version;
}
