package com.electromove.charging.platform.u202422549.shared.infrastructure.persistence.jpa.embeddables;

import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.EnergyUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * JPA embeddable that stores an Energy value object (amount + unit).
 *
 * @author Jorge Mateo León Naupari
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class EnergyPersistenceEmbeddable {

    @Column(precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private EnergyUnit unit;
}
