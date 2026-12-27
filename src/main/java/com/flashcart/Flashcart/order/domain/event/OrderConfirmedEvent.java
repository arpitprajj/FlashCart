package com.flashcart.Flashcart.order.domain.event;

import com.flashcart.Flashcart.common.domain.Money;

import java.time.Instant;
import java.util.UUID;

public record OrderConfirmedEvent(

        UUID eventId,
        UUID orderId,
        UUID userId,
        Money totalAmount,
        Instant occurredAt

) {
}