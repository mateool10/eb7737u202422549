package com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202422549.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.assemblers.ChargingStationPersistenceAssembler;
import com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.repositories.ChargingStationPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository adapter that connects the domain charging station repository with Spring Data JPA.
 *
 * @author Jorge Mateo León Naupari
 */
@Repository
public class ChargingStationRepositoryImpl implements ChargingStationRepository {

    private final ChargingStationPersistenceRepository chargingStationPersistenceRepository;

    public ChargingStationRepositoryImpl(ChargingStationPersistenceRepository chargingStationPersistenceRepository) {
        this.chargingStationPersistenceRepository = chargingStationPersistenceRepository;
    }

    @Override
    public Optional<ChargingStation> findById(Long id) {
        return chargingStationPersistenceRepository.findById(id)
                .map(ChargingStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ChargingStation> findAll() {
        return chargingStationPersistenceRepository.findAll().stream()
                .map(ChargingStationPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public ChargingStation save(ChargingStation chargingStation) {
        var savedEntity = chargingStationPersistenceRepository.saveAndFlush(
                ChargingStationPersistenceAssembler.toPersistenceFromDomain(chargingStation));
        return ChargingStationPersistenceAssembler.toDomainFromPersistence(savedEntity);
    }

    @Override
    public long count() {
        return chargingStationPersistenceRepository.count();
    }
}
