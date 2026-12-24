package com.flashcart.Flashcart.pricing.domain;

import com.flashcart.Flashcart.common.domain.Money;

public interface DiscountPolicy {

    DiscountType type();

    Money apply(Money originalPrice);
}