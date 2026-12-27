package com.flashcart.Flashcart.payment.infrastructure;

import com.flashcart.Flashcart.payment.domain.*;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class StripeProcessor
        implements PaymentProcessor {

    @Override
    public PaymentProvider provider() {
        return PaymentProvider.STRIPE;
    }

    @Override
    public PaymentResult process(
            PaymentRequest request) {

        return new PaymentResult(
                "STRIPE-DEMO-" + UUID.randomUUID(),
                provider(),
                PaymentStatus.PENDING,
                "Simulated Stripe payment initiated"
        );
    }
}