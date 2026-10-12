package com.example.lumini.point.consumers;

import com.example.lumini.point.consumers.dtos.OutboxConsumerDto;
import com.example.lumini.point.consumers.dtos.enums.EventStatus;
import com.example.lumini.point.usecases.reward.DiscountPremium;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxConsumer {

    private final DiscountPremium discountPremium;

    @RabbitListener(queues = "${broker.queue.outbox.name}")
    public void outbox(@Payload OutboxConsumerDto event) {
        log.info("Outbox consumer event={}", event);
        if (!EventStatus.isDone(event.status())) {
            log.info("Status different from expected status={}", event.status());
            return;
        }
        discountPremium.execute(event);
    }
}
