package com.electromove.charging.platform.u202422549.charging.domain.exceptions;

/**
 * Thrown when the requested energy exceeds the available energy of the station.
 *
 * @author Jorge Mateo León Naupari
 */
public class InsufficientEnergyException extends RuntimeException {

    public InsufficientEnergyException() {
        super("Insufficient available energy");
    }
}
