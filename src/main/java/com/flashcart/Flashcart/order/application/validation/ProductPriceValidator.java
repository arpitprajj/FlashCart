package com.flashcart.Flashcart.order.application.validation;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.IllegalFormatException;

@Component
@Order(3)
public class ProductPriceValidator
        implements OrderValidator {

    @Override
    public void validate(
            OrderValidationContext context) {

        if(context.product().getPrice().amount().signum()==0)
            throw new IllegalCallerException("Price Zero");
    }
}