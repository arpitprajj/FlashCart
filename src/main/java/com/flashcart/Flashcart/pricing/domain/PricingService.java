package com.flashcart.Flashcart.pricing.domain;

import com.flashcart.Flashcart.common.domain.Money;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PricingService {

    private final Map<DiscountType, DiscountPolicy> policies;

    public PricingService(List<DiscountPolicy> policies) {

        this.policies = policies.stream()
                .collect(Collectors.toUnmodifiableMap(
                        DiscountPolicy::type,
                        Function.identity()
                ));
    }

    public Money calculate(
            Money originalPrice,
            DiscountType discountType) {

        Objects.requireNonNull(originalPrice);
        Objects.requireNonNull(discountType);

        DiscountPolicy policy = policies.get(discountType);

        if (policy == null) {
            throw new IllegalArgumentException(
                    "Unsupported discount: " + discountType
            );
        }

        return policy.apply(originalPrice);
    }
}