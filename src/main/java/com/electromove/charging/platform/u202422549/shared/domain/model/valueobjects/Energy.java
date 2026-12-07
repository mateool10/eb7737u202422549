package com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Energy value object (amount + unit)
 * - cannot be negative
 * - max 2 decimal places, must fit in DECIMAL(15,2)
 *
 * @author Jorge Mateo León Naupari
 */
public record Energy(BigDecimal amount, EnergyUnit unit) {

    private static final int MAX_SCALE = 2;
    private static final int MAX_INTEGER_DIGITS = 13; // 15 - 2 decimal places

    public Energy {
        if (amount == null) throw new IllegalArgumentException("Energy amount must not be null");
        if (unit == null) throw new IllegalArgumentException("Energy unit must not be null");

        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Energy amount must not be negative");
        }
        // no rounding: values with more decimal places are rejected
        var normalized = amount.stripTrailingZeros();
        if (normalized.scale() > MAX_SCALE) {
            throw new IllegalArgumentException("Energy amount must have at most two decimals");
        }
        if (normalized.precision() - normalized.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("Energy amount exceeds the maximum allowed value");
        }
    }

    public Energy subtract(Energy other) {
        if (other == null || !hasSameUnitAs(other))
            throw new IllegalArgumentException("Energy units must match to subtract");

        var result = amount.subtract(other.amount());
        if (result.signum() < 0) {
            throw new IllegalArgumentException("Energy subtraction must not produce a negative amount");
        }
        return new Energy(result, unit);
    }

    public boolean hasSameUnitAs(Energy other) {
        return other != null && unit == other.unit();
    }

    // true if it is enough to cover the requested amount
    public boolean covers(Energy other) {
        return hasSameUnitAs(other) && amount.compareTo(other.amount()) >= 0;
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    // compareTo so that 10.0 and 10.00 are considered equal
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Energy other)) return false;
        return unit == other.unit() && amount.compareTo(other.amount()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
