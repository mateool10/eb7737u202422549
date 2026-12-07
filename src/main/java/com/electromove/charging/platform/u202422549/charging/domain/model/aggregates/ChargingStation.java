package com.electromove.charging.platform.u202422549.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202422549.charging.domain.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202422549.charging.domain.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202422549.charging.domain.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202422549.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202422549.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.util.regex.Pattern;

/**
 * Charging station aggregate root with a single connector.
 *
 * @author Jorge Mateo León Naupari
 */
@Getter
public class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {

    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("^EM-\\d{6}$");

    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private Energy availableEnergy;
    private Long activeSessionId;
    private final Long version;

    public ChargingStation(Long id, String stationCode, String locationCode, Energy availableEnergy,
                           Long activeSessionId, Long version) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new IllegalArgumentException("Station code must have the format EM-XXXXXX");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code must not be null or blank");
        }
        if (availableEnergy == null) {
            throw new IllegalArgumentException("Available energy must not be null");
        }
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = activeSessionId;
        this.version = version;
    }

    public ChargingStation(String stationCode, String locationCode, Energy availableEnergy) {
        this(null, stationCode, locationCode, availableEnergy, null, null);
    }

    /**
     * Calculates the station status.
     *
     * @return AVAILABLE when there is energy and no active session, otherwise UNAVAILABLE
     */
    public StationStatus getStationStatus() {
        return availableEnergy.isPositive() && activeSessionId == null
                ? StationStatus.AVAILABLE
                : StationStatus.UNAVAILABLE;
    }

    /**
     * Checks if the station can accept a new charging session.
     *
     * @return true only when the station status is AVAILABLE
     */
    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    /**
     * Checks if the requested energy uses the same unit as the station.
     *
     * @param requestedEnergy the requested energy
     * @return true if the units match
     */
    public boolean acceptsUnitOf(Energy requestedEnergy) {
        return availableEnergy.hasSameUnitAs(requestedEnergy);
    }

    /**
     * Checks if the available energy covers the requested energy.
     *
     * @param requestedEnergy the requested energy
     * @return true if the available energy is enough
     */
    public boolean hasEnoughEnergyFor(Energy requestedEnergy) {
        return availableEnergy.covers(requestedEnergy);
    }

    /**
     * Checks if a session was already assigned to this station.
     *
     * @param sessionId the session id
     * @return true if the session is the active session of the station
     */
    public boolean hasProcessedSession(Long sessionId) {
        return sessionId != null && sessionId.equals(activeSessionId);
    }

    /**
     * Validates that a reservation can be made, in the order eligibility, unit and energy.
     *
     * @param requestedEnergy the requested energy
     * @throws ChargingStationUnavailableException if the station is not eligible for charging
     * @throws EnergyUnitMismatchException         if the unit is different from the station unit
     * @throws InsufficientEnergyException         if the requested energy exceeds the available energy
     */
    public void validateReservation(Energy requestedEnergy) {
        if (!isEligibleForCharging()) {
            throw new ChargingStationUnavailableException();
        }
        if (!acceptsUnitOf(requestedEnergy)) {
            throw new EnergyUnitMismatchException();
        }
        if (!hasEnoughEnergyFor(requestedEnergy)) {
            throw new InsufficientEnergyException();
        }
    }

    /**
     * Discounts the requested energy from the available energy.
     *
     * @param requestedEnergy the energy to discount
     */
    public void consumeEnergy(Energy requestedEnergy) {
        availableEnergy = availableEnergy.subtract(requestedEnergy);
    }

    /**
     * Occupies the connector with a session.
     *
     * @param sessionId the id of the session that occupies the connector
     * @throws ChargingStationUnavailableException if the connector is already occupied
     */
    public void assignActiveSession(Long sessionId) {
        if (activeSessionId != null) {
            throw new ChargingStationUnavailableException();
        }
        activeSessionId = sessionId;
    }
}
