package com.electromove.charging.platform.u202422549.charging.domain.exceptions;

/**
 * Thrown when a charging station is not eligible for charging.
 *
 * @author Jorge Mateo León Naupari
 */
public class ChargingStationUnavailableException extends RuntimeException {

    public ChargingStationUnavailableException() {
        super("Charging station is unavailable");
    }
}
