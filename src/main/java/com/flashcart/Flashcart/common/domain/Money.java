package com.flashcart.Flashcart.common.domain;



import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;

public record Money(
        BigDecimal amount,
        Currency currency
) {

    public Money {
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);

        if (amount.signum() < 0) {
            throw new IllegalArgumentException(
                    "Amount cannot be negative"
            );
        }

        amount = amount.stripTrailingZeros();
    }

    public Money add(Money other) {

        if (!currency.equals(other.currency())) {
            throw new IllegalArgumentException(
                    "Currency mismatch"
            );
        }

        return new Money(
                amount.add(other.amount()),
                currency
        );
    }

    public Money multiply(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }

        return new Money(
                amount.multiply(
                        BigDecimal.valueOf(quantity)
                ),
                currency
        );
    }
}