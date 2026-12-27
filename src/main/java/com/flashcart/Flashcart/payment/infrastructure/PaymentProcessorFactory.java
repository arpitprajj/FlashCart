package com.flashcart.Flashcart.payment.infrastructure;

import com.flashcart.Flashcart.payment.domain.PaymentProcessor;
import com.flashcart.Flashcart.payment.domain.PaymentProvider;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class PaymentProcessorFactory {

    private final Map<
                PaymentProvider,
                PaymentProcessor
                > processors;

    public PaymentProcessorFactory(
            List<PaymentProcessor> processors) {

        this.processors = processors.stream()
                .collect(Collectors.toUnmodifiableMap(
                        PaymentProcessor::provider,
                        Function.identity()
                ));
    }

    public PaymentProcessor getProcessor(
            PaymentProvider provider) {

        Objects.requireNonNull(provider);

        PaymentProcessor processor =
                processors.get(provider);

        if (processor == null) {

            throw new IllegalArgumentException(
                    "Unsupported provider: " + provider
            );
        }

        return processor;
    }
}