package com.flashcart.Flashcart.payment.infrastructure;

import com.flashcart.Flashcart.payment.domain.*;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class RazorpayProcessor
        implements PaymentProcessor {

    @Override
    public PaymentProvider provider() {
        return PaymentProvider.RAZORPAY;
    }

    @Override
    public PaymentResult process(
            PaymentRequest request) {

        return new PaymentResult(
                "RZP-DEMO-" + UUID.randomUUID(),
                provider(),
                PaymentStatus.PENDING,
                "Simulated Razorpay payment initiated"
        );
    }
}