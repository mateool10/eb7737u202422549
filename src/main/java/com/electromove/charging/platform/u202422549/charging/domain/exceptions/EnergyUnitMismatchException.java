package com.electromove.charging.platform.u202422549.charging.domain.exceptions;

/**
 * Thrown when the requested energy unit is different from the station unit.
 *
 * @author Jorge Mateo León Naupari
 */
public class EnergyUnitMismatchException extends RuntimeException {

    public EnergyUnitMismatchException() {
        super("Requested energy unit does not match the station unit");
    }
}
