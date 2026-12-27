package com.flashcart.Flashcart.order.application.validation;

import com.flashcart.Flashcart.product.domain.Product;

import java.util.Objects;
import java.util.UUID;

public record OrderValidationContext(

        UUID userId,
        Product product,
        int quantity

) {

    public OrderValidationContext {

        Objects.requireNonNull(userId);
        Objects.requireNonNull(product);

        if (quantity <= 0) {

            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }
    }
}