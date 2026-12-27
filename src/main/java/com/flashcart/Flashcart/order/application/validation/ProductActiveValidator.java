package com.flashcart.Flashcart.order.application.validation;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class ProductActiveValidator
        implements OrderValidator {

    @Override
    public void validate(
            OrderValidationContext context) {

        if (!context.product().isActive()) {

            throw new IllegalStateException(
                    "Product is inactive"
            );
        }
    }
}