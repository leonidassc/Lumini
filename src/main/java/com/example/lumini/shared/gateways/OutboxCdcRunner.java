package com.example.lumini.shared.gateways;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.debezium.engine.ChangeEvent;
import io.debezium.engine.DebeziumEngine;
import io.debezium.engine.format.Json;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Component
@RequiredArgsConstructor
public class OutboxCdcRunner {

    private final io.debezium.config.Configuration connectorConfig;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    @Value("${broker.exchange.outbox:lumini.outbox}")
    private String exchange;
    @Value("${broker.routing-key.outbox:outbox}")
    private String routingKey;

    private DebeziumEngine<ChangeEvent<String, String>> engine;
    private ExecutorService executor;

    @PostConstruct
    void start() {
        engine = DebeziumEngine.create(Json.class)
                .using(connectorConfig.asProperties())
                .using((success, message, error) -> {
                    if (!success) {
                        log.error("Debezium stopped: {}", message, error);
                    }
                })
                .notifying(this::handle)
                .build();

        executor = Executors.newSingleThreadExecutor();
        executor.execute(engine);
    }

    private void handle(ChangeEvent<String, String> event) {
        if (event.value() == null) {
            return;
        }
        Envelope envelope = objectMapper.readValue(event.value(), Envelope.class);
        if (!"c".equals(envelope.op()) || envelope.after() == null) {
            return;
        }
        Message message = MessageBuilder
                .withBody(envelope.after().payload().getBytes(StandardCharsets.UTF_8))
                .setContentType(MessageProperties.CONTENT_TYPE_JSON)
                .build();
        rabbitTemplate.send(exchange, routingKey, message);
    }

    @PreDestroy
    void stop() throws IOException {
        if (engine != null) {
            engine.close();
        }
        if (executor != null) {
            executor.shutdown();
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Envelope(Row after, String op) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Row(Long id, String payload) {}
}
