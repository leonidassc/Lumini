package com.example.lumini.reward.consumers;

import com.example.lumini.reward.consumers.dtos.OutboxConsumerDto;
import com.example.lumini.reward.consumers.dtos.enums.EventStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OutboxConsumer {

    @RabbitListener(queues = "${broker.queue.outbox.name}")
    public void outbox(@Payload OutboxConsumerDto event) {
        log.info("Outbox consumer event={}", event);
        if (!EventStatus.isDone(event.status())) {
            log.info("Status different from expected status={}", event.status());
            return;
        }
    }
}
