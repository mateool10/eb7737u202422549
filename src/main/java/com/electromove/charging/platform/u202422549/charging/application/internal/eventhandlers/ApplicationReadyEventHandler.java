package com.electromove.charging.platform.u202422549.charging.application.internal.eventhandlers;

import com.electromove.charging.platform.u202422549.charging.application.commands.SeedChargingStationsCommand;
import com.electromove.charging.platform.u202422549.charging.application.commandservices.ChargingStationCommandService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Application lifecycle handler that seeds the charging stations when the application is ready.
 *
 * @author Jorge Mateo León Naupari
 */
@Service
public class ApplicationReadyEventHandler {
    private final ChargingStationCommandService chargingStationCommandService;

    public ApplicationReadyEventHandler(ChargingStationCommandService chargingStationCommandService) {
        this.chargingStationCommandService = chargingStationCommandService;
    }

    /**
     * Handles the application ready event and seeds the stations if the table is empty.
     *
     * @param event the Spring Boot {@link ApplicationReadyEvent}
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        chargingStationCommandService.handle(new SeedChargingStationsCommand());
    }
}
