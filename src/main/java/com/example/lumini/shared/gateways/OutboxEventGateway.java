package com.example.lumini.shared.gateways;

import com.example.lumini.shared.domain.Outbox;

public interface OutboxEventGateway {

    void save(Outbox outbox);

}
