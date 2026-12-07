package com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202422549.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.embeddables.EnergyPersistenceEmbeddable;
import com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for charging sessions.
 *
 * @author Jorge Mateo León Naupari
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "charging_sessions")
public class ChargingSessionPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String vehiclePlate;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_energy_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_energy_unit", nullable = false, length = 10))})
    private EnergyPersistenceEmbeddable requestedEnergy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SessionStatus sessionStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
