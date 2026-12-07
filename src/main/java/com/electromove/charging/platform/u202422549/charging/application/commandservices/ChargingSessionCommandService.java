package com.electromove.charging.platform.u202422549.charging.application.commandservices;

import com.electromove.charging.platform.u202422549.charging.application.commands.RegisterChargingSessionCommand;
import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202422549.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202422549.shared.application.result.Result;

/**
 * Command service for charging sessions.
 *
 * @author Jorge Mateo León Naupari
 */
public interface ChargingSessionCommandService {

    /**
     * Handles the registration of a charging session.
     *
     * @param command the {@link RegisterChargingSessionCommand} command
     * @return a {@link Result} with the registered session or the error
     */
    Result<ChargingSession, ApplicationError> handle(RegisterChargingSessionCommand command);
}
