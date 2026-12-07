package com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.entities.ChargingStationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data repository for charging station persistence entities.
 *
 * @author Jorge Mateo León Naupari
 */
@Repository
public interface ChargingStationPersistenceRepository extends JpaRepository<ChargingStationPersistenceEntity, Long> {
}
