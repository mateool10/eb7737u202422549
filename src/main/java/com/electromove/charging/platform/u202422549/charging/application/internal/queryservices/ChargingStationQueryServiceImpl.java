package com.electromove.charging.platform.u202422549.charging.application.internal.queryservices;

import com.electromove.charging.platform.u202422549.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202422549.charging.application.queryservices.ChargingStationQueryService;
import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202422549.charging.domain.repositories.ChargingStationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementation of the charging station query service.
 *
 * @author Jorge Mateo León Naupari
 */
@Service
public class ChargingStationQueryServiceImpl implements ChargingStationQueryService {
    private final ChargingStationRepository chargingStationRepository;

    public ChargingStationQueryServiceImpl(ChargingStationRepository chargingStationRepository) {
        this.chargingStationRepository = chargingStationRepository;
    }

    /**
     * Gets all the charging stations with their current data.
     *
     * @param query the {@link GetAllChargingStationsQuery} query
     * @return the list of stations
     */
    @Override
    public List<ChargingStation> handle(GetAllChargingStationsQuery query) {
        return chargingStationRepository.findAll();
    }
}
