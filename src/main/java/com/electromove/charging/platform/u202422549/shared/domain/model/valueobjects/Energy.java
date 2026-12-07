package com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Energy value object with a non negative amount of at most two decimals and its unit.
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
        var normalized = amount.stripTrailingZeros();
        if (normalized.scale() > MAX_SCALE) {
            throw new IllegalArgumentException("Energy amount must have at most two decimals");
        }
        if (normalized.precision() - normalized.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("Energy amount exceeds the maximum allowed value");
        }
    }

    /**
     * Subtracts another energy with the same unit.
     *
     * @param other the energy to subtract
     * @return a new {@link Energy} with the remaining amount
     */
    public Energy subtract(Energy other) {
        if (other == null || !hasSameUnitAs(other))
            throw new IllegalArgumentException("Energy units must match to subtract");

        var result = amount.subtract(other.amount());
        if (result.signum() < 0) {
            throw new IllegalArgumentException("Energy subtraction must not produce a negative amount");
        }
        return new Energy(result, unit);
    }

    /**
     * Checks if another energy has the same unit.
     *
     * @param other the energy to compare
     * @return true if both energies have the same unit
     */
    public boolean hasSameUnitAs(Energy other) {
        return other != null && unit == other.unit();
    }

    /**
     * Checks if this energy is enough to cover another energy with the same unit.
     *
     * @param other the requested energy
     * @return true if the units match and this amount is greater than or equal to the other amount
     */
    public boolean covers(Energy other) {
        return hasSameUnitAs(other) && amount.compareTo(other.amount()) >= 0;
    }

    /**
     * Checks if the amount is greater than zero.
     *
     * @return true if the amount is positive
     */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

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
