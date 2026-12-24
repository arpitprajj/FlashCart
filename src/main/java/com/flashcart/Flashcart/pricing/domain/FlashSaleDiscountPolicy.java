package com.flashcart.Flashcart.pricing.domain;

import com.flashcart.Flashcart.common.domain.Money;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FlashSaleDiscountPolicy
        implements DiscountPolicy {

    private static final BigDecimal MULTIPLIER =
            new BigDecimal("0.80");

    @Override
    public DiscountType type() {
        return DiscountType.FLASH_SALE;
    }

    @Override
    public Money apply(Money originalPrice) {

        BigDecimal discountedAmount =
                originalPrice.amount()
                        .multiply(MULTIPLIER)
                        .setScale(2, RoundingMode.HALF_UP);

        return new Money(
                discountedAmount,
                originalPrice.currency()
        );
    }
}