package com.electromove.charging.platform.u202422549.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202422549.charging.domain.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202422549.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202422549.charging.domain.repositories.ChargingStationRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Synchronous handler that reserves the station energy and connector when a charging session is created.
 *
 * @author Jorge Mateo León Naupari
 */
@Component
public class ChargingSessionCreatedEventHandler {
    private final ChargingStationRepository chargingStationRepository;

    public ChargingSessionCreatedEventHandler(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    /**
     * Revalidates the station and assigns the session. If the session was already processed it ends without changes.
     *
     * @param event the {@link ChargingSessionCreatedEvent} event
     */
    @EventListener
    public void on(ChargingSessionCreatedEvent event) {
        var chargingStation = chargingStationRepository.findById(event.stationId())
                .orElseThrow(ChargingStationUnavailableException::new);
        if (chargingStation.hasProcessedSession(event.sessionId())) {
            return;
        }
        chargingStation.validateReservation(event.requestedEnergy());
        chargingStation.consumeEnergy(event.requestedEnergy());
        chargingStation.assignActiveSession(event.sessionId());
        chargingStationRepository.save(chargingStation);
    }
}
