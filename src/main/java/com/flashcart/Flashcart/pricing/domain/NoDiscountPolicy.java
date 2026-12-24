package com.flashcart.Flashcart.pricing.domain;

import com.flashcart.Flashcart.common.domain.Money;
import org.springframework.stereotype.Component;

@Component
public class NoDiscountPolicy
        implements DiscountPolicy {

    @Override
    public DiscountType type() {
        return DiscountType.NONE;
    }

    @Override
    public Money apply(Money originalPrice) {
        return originalPrice;
    }
}