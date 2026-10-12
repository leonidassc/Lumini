package com.example.lumini.shared.services;

import com.example.lumini.shared.domain.enums.OutboxEvent;
import com.example.lumini.shared.gateways.OutboxEventGateway;
import com.example.lumini.shared.domain.Outbox;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class OutboxService {

    private final ObjectMapper objectMapper;
    private final OutboxEventGateway outboxEventGateway;

    public void save(final Object obj, final OutboxEvent event) {
        outboxEventGateway.save(Outbox.builder()
                .payload(objectMapper.writeValueAsString(obj))
                .event(event)
                .build());
    }
}
