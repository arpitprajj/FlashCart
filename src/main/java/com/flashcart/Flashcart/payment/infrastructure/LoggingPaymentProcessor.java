package com.flashcart.Flashcart.payment.infrastructure;

import com.flashcart.Flashcart.payment.domain.PaymentProcessor;
import com.flashcart.Flashcart.payment.domain.PaymentProvider;
import com.flashcart.Flashcart.payment.domain.PaymentRequest;
import com.flashcart.Flashcart.payment.domain.PaymentResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

public class LoggingPaymentProcessor
        implements PaymentProcessor {

    private static final Logger log =
            LoggerFactory.getLogger(
                    LoggingPaymentProcessor.class
            );

    private final PaymentProcessor delegate;

    public LoggingPaymentProcessor(
            PaymentProcessor delegate) {

        this.delegate =
                Objects.requireNonNull(delegate);
    }

    @Override
    public PaymentProvider provider() {

        return delegate.provider();
    }

    @Override
    public PaymentResult process(
            PaymentRequest request) {

        long start = System.nanoTime();

        try {

            return delegate.process(request);

        } finally {

            long duration = System.nanoTime() - start;

            log.info(
                    "Payment provider {} took {} ms",
                    provider(),
                    duration / 1_000_000.0
            );
        }
    }
}