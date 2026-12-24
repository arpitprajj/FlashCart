package com.flashcart.Flashcart.product.domain;

import java.util.Optional;
import java.util.UUID;

public interface ProductReader {

    Optional<Product> findById(UUID id);

    Optional<Product> findBySku(String sku);
}