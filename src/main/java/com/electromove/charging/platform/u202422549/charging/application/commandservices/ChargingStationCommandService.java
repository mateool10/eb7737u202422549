package com.electromove.charging.platform.u202422549.charging.application.commandservices;

import com.electromove.charging.platform.u202422549.charging.application.commands.SeedChargingStationsCommand;

/**
 * Command service for charging stations.
 *
 * @author Jorge Mateo León Naupari
 */
public interface ChargingStationCommandService {

    void handle(SeedChargingStationsCommand command);
}
