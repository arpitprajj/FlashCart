package com.flashcart.Flashcart.product.infrastructure;

import com.flashcart.Flashcart.product.domain.Product;
import com.flashcart.Flashcart.product.domain.ProductRepository;

import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InMemoryProductRepository
        implements ProductRepository {

    private final Map<UUID, Product> products =
            new HashMap<>();

    @Override
    public Product save(Product product) {

        products.put(product.getId(), product);

        return product;
    }

    @Override
    public Optional<Product> findById(UUID id) {

        return Optional.ofNullable(products.get(id));
    }

    @Override
    public Optional<Product> findBySku(String sku) {

        return products.values()
                .stream()
                .filter(product ->
                        product.getSku().equals(sku))
                .findFirst();
    }
}