package com.flashcart.Flashcart.payment.domain;

public interface PaymentProcessor {

    PaymentProvider provider();

    PaymentResult process(PaymentRequest request);
}