package com.flashcart.Flashcart.pricing.domain;


import com.flashcart.Flashcart.common.domain.Money;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

@SpringJUnitConfig(classes = {
        PricingService.class,
        NoDiscountPolicy.class,
        FlashSaleDiscountPolicy.class,
        PremiumDiscountPolicy.class,
        FestivalDiscountPolicy.class
})
class PricingServiceIntegrationTest {

    @Autowired
    private PricingService pricingService;

    @Test
    void shouldApplyPremiumDiscount() {

        Money originalPrice = new Money(
                new BigDecimal("1000"),
                Currency.getInstance("INR")
        );

        Money result = pricingService.calculate(
                originalPrice,
                DiscountType.PREMIUM
        );

        Money expected = new Money(
                new BigDecimal("900"),
                Currency.getInstance("INR")
        );

        assertEquals(expected, result);
    }
}