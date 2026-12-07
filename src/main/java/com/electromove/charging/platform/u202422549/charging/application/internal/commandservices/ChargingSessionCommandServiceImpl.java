package com.electromove.charging.platform.u202422549.charging.application.internal.commandservices;

import com.electromove.charging.platform.u202422549.charging.application.commands.RegisterChargingSessionCommand;
import com.electromove.charging.platform.u202422549.charging.application.commandservices.ChargingSessionCommandService;
import com.electromove.charging.platform.u202422549.charging.domain.exceptions.ChargingStationUnavailableException;
import com.electromove.charging.platform.u202422549.charging.domain.exceptions.EnergyUnitMismatchException;
import com.electromove.charging.platform.u202422549.charging.domain.exceptions.InsufficientEnergyException;
import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202422549.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202422549.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202422549.shared.application.result.ApplicationError;
import com.electromove.charging.platform.u202422549.shared.application.result.Result;
import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202422549.shared.domain.model.valueobjects.EnergyUnit;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

/**
 * Implementation of the charging session command service.
 *
 * @author Jorge Mateo León Naupari
 */
@Service
public class ChargingSessionCommandServiceImpl implements ChargingSessionCommandService {
    private final ChargingSessionRepository chargingSessionRepository;
    private final ChargingStationRepository chargingStationRepository;

    public ChargingSessionCommandServiceImpl(ChargingSessionRepository chargingSessionRepository,
                                             ChargingStationRepository chargingStationRepository) {
        this.chargingSessionRepository = chargingSessionRepository;
        this.chargingStationRepository = chargingStationRepository;
    }

    /**
     * Registers a charging session validating, in order, the session data (400), the station
     * existence (404), the station eligibility (409), the energy unit (422) and the available energy (422).
     *
     * @param command the {@link RegisterChargingSessionCommand} command
     * @return a {@link Result} with the registered session or the error
     */
    @Override
    @Transactional
    public Result<ChargingSession, ApplicationError> handle(RegisterChargingSessionCommand command) {
        try {
            var chargingSession = new ChargingSession(
                    command.stationId(),
                    command.vehiclePlate(),
                    new Energy(command.requestedEnergyAmount(), toEnergyUnit(command.requestedEnergyUnit())),
                    command.requestedAt());

            var chargingStation = chargingStationRepository.findById(command.stationId());
            if (chargingStation.isEmpty()) {
                return rollbackWith(ApplicationError.notFound("Charging_Station", command.stationId().toString()));
            }
            chargingStation.get().validateReservation(chargingSession.getRequestedEnergy());

            return Result.success(chargingSessionRepository.save(chargingSession));
        } catch (ChargingStationUnavailableException e) {
            return rollbackWith(ApplicationError.conflict("Charging_Station", e.getMessage()));
        } catch (EnergyUnitMismatchException e) {
            return rollbackWith(ApplicationError.ruleViolation("Energy_Unit", e.getMessage()));
        } catch (InsufficientEnergyException e) {
            return rollbackWith(ApplicationError.ruleViolation("Insufficient_Energy", e.getMessage()));
        } catch (OptimisticLockingFailureException e) {
            return rollbackWith(ApplicationError.conflict("Concurrent_Update",
                    "The charging station was updated by another request"));
        } catch (IllegalArgumentException e) {
            return rollbackWith(ApplicationError.validationError("ChargingSession", e.getMessage()));
        }
    }

    private EnergyUnit toEnergyUnit(String unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Energy unit must not be null");
        }
        try {
            return EnergyUnit.valueOf(unit);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Energy unit must be KWH or WH");
        }
    }

    private Result<ChargingSession, ApplicationError> rollbackWith(ApplicationError error) {
        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        return Result.failure(error);
    }
}
