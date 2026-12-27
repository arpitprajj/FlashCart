package com.flashcart.Flashcart.notification.application;

import com.flashcart.Flashcart.order.domain.event.OrderConfirmedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderNotificationListener {

    private static final Logger log =
            LoggerFactory.getLogger(
                    OrderNotificationListener.class
            );

    @EventListener
    public void handle(OrderConfirmedEvent event) {

        log.info(
                "Sending confirmation for order {}",
                event.orderId()
        );
    }
}