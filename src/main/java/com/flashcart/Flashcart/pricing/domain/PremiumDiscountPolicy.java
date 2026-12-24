package com.flashcart.Flashcart.pricing.domain;

import com.flashcart.Flashcart.common.domain.Money;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class PremiumDiscountPolicy implements DiscountPolicy{
    private static final BigDecimal MULTIPLIER=new BigDecimal("0.90");
    @Override
    public DiscountType type() {
        return DiscountType.PREMIUM;
    }

    @Override
    public Money apply(Money originalPrice) {

        BigDecimal discountedPrice=originalPrice.amount().multiply(MULTIPLIER)
                .setScale(2, RoundingMode.HALF_UP);

        return new Money(discountedPrice,originalPrice.currency());
    }
}
