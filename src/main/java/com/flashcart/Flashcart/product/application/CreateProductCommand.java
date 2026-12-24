package com.flashcart.Flashcart.product.application;



import com.flashcart.Flashcart.common.domain.Money;

public record CreateProductCommand(

        String sku,
        String name,
        String description,
        Money price

) {
}