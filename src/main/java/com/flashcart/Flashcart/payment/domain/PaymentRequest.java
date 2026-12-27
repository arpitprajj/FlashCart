package com.flashcart.Flashcart.payment.domain;

import com.flashcart.Flashcart.common.domain.Money;

import java.util.Objects;
import java.util.UUID;

public record PaymentRequest(

        UUID orderId,
        Money amount,
        String idempotencyKey

) {

    public PaymentRequest {

        Objects.requireNonNull(orderId);
        Objects.requireNonNull(amount);

        if (amount.amount().signum() <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive"
            );
        }

        if (idempotencyKey == null ||
                idempotencyKey.isBlank()) {

            throw new IllegalArgumentException(
                    "Idempotency key is required"
            );
        }
    }
}