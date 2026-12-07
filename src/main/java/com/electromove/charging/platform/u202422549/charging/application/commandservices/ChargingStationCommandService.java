package com.electromove.charging.platform.u202422549.charging.application.commandservices;

import com.electromove.charging.platform.u202422549.charging.application.commands.SeedChargingStationsCommand;

/**
 * Command service for charging stations.
 *
 * @author Jorge Mateo León Naupari
 */
public interface ChargingStationCommandService {

    /**
     * Handles the seeding of the initial charging stations.
     *
     * @param command the {@link SeedChargingStationsCommand} command
     */
    void handle(SeedChargingStationsCommand command);
}
