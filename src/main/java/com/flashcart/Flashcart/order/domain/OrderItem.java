package com.flashcart.Flashcart.order.domain;

import com.flashcart.Flashcart.common.domain.Money;

import java.util.Objects;
import java.util.UUID;

public record OrderItem(

        UUID productId,
        int quantity,
        Money unitPrice

) {

    public OrderItem {

        Objects.requireNonNull(productId);
        Objects.requireNonNull(unitPrice);

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }
    }

    public Money subtotal() {

        return unitPrice.multiply(quantity);
    }
}