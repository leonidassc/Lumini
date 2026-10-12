package com.example.lumini.shared.gateways;

import com.example.lumini.shared.domain.Outbox;
import com.example.lumini.shared.entities.OutboxEventEntity;
import com.example.lumini.shared.repositories.OutboxEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OutboxEventGatewayImpl implements OutboxEventGateway {

    private final OutboxEventRepository outboxEventRepository;

    @Override
    public void save(final Outbox outbox) {
        this.outboxEventRepository.save(OutboxEventEntity.fromDomain(outbox));
    }
}
