package com.flashcart.Flashcart.payment.application;

import com.flashcart.Flashcart.payment.domain.PaymentProcessor;
import com.flashcart.Flashcart.payment.domain.PaymentProvider;
import com.flashcart.Flashcart.payment.domain.PaymentRequest;
import com.flashcart.Flashcart.payment.domain.PaymentResult;
import com.flashcart.Flashcart.payment.infrastructure.PaymentProcessorFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentProcessorFactory factory;

    public PaymentService(
            PaymentProcessorFactory factory) {

        this.factory = factory;
    }

    public PaymentResult initiatePayment(
            PaymentProvider provider,
            PaymentRequest request) {

        PaymentProcessor processor =
                factory.getProcessor(provider);

        return processor.process(request);
    }
}