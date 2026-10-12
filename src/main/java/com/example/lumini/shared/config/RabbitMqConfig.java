package com.example.lumini.shared.config;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RabbitMqConfig {

    @Bean
    DirectExchange outboxExchange(@Value("${broker.exchange.outbox:lumini.outbox}") String name) {
        return new DirectExchange(name, true, false);
    }

    @Bean
    Queue outboxQueue(@Value("${broker.queue.outbox.name}") String name) {
        return new Queue(name, true);
    }

    @Bean
    Binding outboxBinding(Queue outboxQueue, DirectExchange outboxExchange,
                          @Value("${broker.routing-key.outbox:outbox}") String routingKey) {
        return BindingBuilder.bind(outboxQueue).to(outboxExchange).with(routingKey);
    }

    @Bean
    public MessageConverter jacksonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}