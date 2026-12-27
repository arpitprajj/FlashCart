package com.flashcart.Flashcart.order.application.validation;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderValidationPipeline {

    private final List<OrderValidator> validators;

    public OrderValidationPipeline(
            List<OrderValidator> validators) {

        this.validators = List.copyOf(validators);
    }

    public void validate(
            OrderValidationContext context) {

        for (OrderValidator validator : validators) {

            validator.validate(context);
        }
    }
}