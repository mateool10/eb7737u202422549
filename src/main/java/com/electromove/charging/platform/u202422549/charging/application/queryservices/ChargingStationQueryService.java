package com.electromove.charging.platform.u202422549.charging.application.queryservices;

import com.electromove.charging.platform.u202422549.charging.application.queries.GetAllChargingStationsQuery;
import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingStation;

import java.util.List;

/**
 * Query service for charging stations.
 *
 * @author Jorge Mateo León Naupari
 */
public interface ChargingStationQueryService {

    /**
     * Handles the query to get all the charging stations.
     *
     * @param query the {@link GetAllChargingStationsQuery} query
     * @return the list of charging stations
     */
    List<ChargingStation> handle(GetAllChargingStationsQuery query);
}
