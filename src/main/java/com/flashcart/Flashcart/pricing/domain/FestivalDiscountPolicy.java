package com.flashcart.Flashcart.pricing.domain;

import com.flashcart.Flashcart.common.domain.Money;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FestivalDiscountPolicy implements DiscountPolicy{
    private final BigDecimal MULTI=new BigDecimal("0.85");
    @Override
    public DiscountType type() {
        return DiscountType.FESTIVAL;
    }

    @Override
    public Money apply(Money originalPrice) {
        BigDecimal discountedPrice=originalPrice.amount()
                .multiply(MULTI)
                .setScale(2, RoundingMode.HALF_UP);
        return new Money(discountedPrice,originalPrice.currency());
    }
}
