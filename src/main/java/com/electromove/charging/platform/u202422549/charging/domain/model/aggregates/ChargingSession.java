package com.electromove.charging.platform.u202422549.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202422549.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202422549.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202422549.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.Energy;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

/**
 * Charging session aggregate root that reserves energy and the connector of a station.
 *
 * @author Jorge Mateo León Naupari
 */
@Getter
public class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {

    private static final Pattern VEHICLE_PLATE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id;
    private final Long stationId;
    private final String vehiclePlate;
    private final Energy requestedEnergy;
    private final SessionStatus sessionStatus;
    private final LocalDateTime requestedAt;

    public ChargingSession(Long id, Long stationId, String vehiclePlate, Energy requestedEnergy,
                           SessionStatus sessionStatus, LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("Station id must be a positive number");
        }
        if (vehiclePlate == null || !VEHICLE_PLATE_PATTERN.matcher(vehiclePlate).matches()) {
            throw new IllegalArgumentException("Vehicle plate must have 3 uppercase letters and 3 digits");
        }
        if (requestedEnergy == null || !requestedEnergy.isPositive()) {
            throw new IllegalArgumentException("Requested energy must be greater than zero");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested date and time must not be null");
        }
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested date and time must not be in the future");
        }
        this.id = id;
        this.stationId = stationId;
        this.vehiclePlate = vehiclePlate;
        this.requestedEnergy = requestedEnergy;
        this.sessionStatus = sessionStatus != null ? sessionStatus : SessionStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    public ChargingSession(Long stationId, String vehiclePlate, Energy requestedEnergy, LocalDateTime requestedAt) {
        this(null, stationId, vehiclePlate, requestedEnergy, SessionStatus.PENDING, requestedAt);
    }

    /**
     * Registers the created event once the session has its generated id.
     */
    public void onCreated() {
        registerDomainEvent(new ChargingSessionCreatedEvent(stationId, id, requestedEnergy, requestedAt));
    }
}
