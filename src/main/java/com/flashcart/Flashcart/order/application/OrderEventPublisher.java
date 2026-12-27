package com.flashcart.Flashcart.order.application;

import com.flashcart.Flashcart.order.domain.Order;
import com.flashcart.Flashcart.order.domain.event.OrderConfirmedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class OrderEventPublisher {

    private final ApplicationEventPublisher publisher;

    public OrderEventPublisher(
            ApplicationEventPublisher publisher) {

        this.publisher = publisher;
    }

    public void publishConfirmed(Order order) {

        OrderConfirmedEvent event =
                new OrderConfirmedEvent(
                        UUID.randomUUID(),
                        order.getId(),
                        order.getUserId(),
                        order.getTotalAmount(),
                        Instant.now()
                );

        publisher.publishEvent(event);
    }
}