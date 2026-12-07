package com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202422549.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202422549.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.assemblers.ChargingSessionPersistenceAssembler;
import com.electromove.charging.platform.u202422549.charging.infrastructure.persistence.jpa.repositories.ChargingSessionPersistenceRepository;
import com.electromove.charging.platform.u202422549.shared.infrastructure.events.DomainEventPublisher;
import org.springframework.stereotype.Repository;

/**
 * Repository adapter that connects the domain charging session repository with Spring Data JPA.
 *
 * @author Jorge Mateo León Naupari
 */
@Repository
public class ChargingSessionRepositoryImpl implements ChargingSessionRepository {

    private final ChargingSessionPersistenceRepository chargingSessionPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ChargingSessionRepositoryImpl(ChargingSessionPersistenceRepository chargingSessionPersistenceRepository,
                                         DomainEventPublisher domainEventPublisher) {
        this.chargingSessionPersistenceRepository = chargingSessionPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public ChargingSession save(ChargingSession chargingSession) {
        var savedEntity = chargingSessionPersistenceRepository.save(
                ChargingSessionPersistenceAssembler.toPersistenceFromDomain(chargingSession));
        var savedSession = ChargingSessionPersistenceAssembler.toDomainFromPersistence(savedEntity);
        savedSession.onCreated();
        domainEventPublisher.publishAndClearEvents(savedSession);
        return savedSession;
    }
}
