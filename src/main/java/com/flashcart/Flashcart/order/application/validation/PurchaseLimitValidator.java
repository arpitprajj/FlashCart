package com.flashcart.Flashcart.order.application.validation;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class PurchaseLimitValidator
        implements OrderValidator {

    private static final int MAX_QUANTITY = 5;

    @Override
    public void validate(
            OrderValidationContext context) {

        if (context.quantity() > MAX_QUANTITY) {

            throw new IllegalArgumentException(
                    "Maximum purchase quantity is "
                            + MAX_QUANTITY
            );
        }
    }
}