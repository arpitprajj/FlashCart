package com.flashcart.Flashcart.payment.domain;

public record PaymentResult(

        String transactionId,
        PaymentProvider provider,
        PaymentStatus status,
        String message

) {
}