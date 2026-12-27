package com.flashcart.Flashcart.analytics.application;

import com.flashcart.Flashcart.order.domain.event.OrderConfirmedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class OrderAnalyticsListener {

    private static final Logger log =
            LoggerFactory.getLogger(
                    OrderAnalyticsListener.class
            );

    @EventListener
    public void handle(OrderConfirmedEvent event) {

        log.info(
                "Recording confirmed order {}",
                event.orderId()
        );
    }
}