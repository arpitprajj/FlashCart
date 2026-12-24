package com.flashcart.Flashcart.product.application;

import com.flashcart.Flashcart.common.domain.Money;
import com.flashcart.Flashcart.product.domain.Product;
import com.flashcart.Flashcart.product.domain.ProductRepository;

import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = Objects.requireNonNull(repository);
    }

    public Product createProduct(
            CreateProductCommand command) {

        Objects.requireNonNull(command);

        Product product = new Product(
                command.sku(),
                command.name(),
                command.description(),
                command.price()
        );

        if (repository.findBySku(product.getSku())
                .isPresent()) {

            throw new IllegalStateException(
                    "Product SKU already exists: "
                            + product.getSku()
            );
        }

        return repository.save(product);
    }

    public Product getProduct(UUID id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException(
                                "Product not found: " + id
                        )
                );
    }

    public Product changePrice(
            UUID productId,
            Money newPrice) {

        Product product = getProduct(productId);

        product.changePrice(newPrice);

        return repository.save(product);
    }

    public Product renameProduct(
            UUID productId,
            String newName) {

        Product product = getProduct(productId);

        product.rename(newName);

        return repository.save(product);
    }

    public Product deactivateProduct(UUID productId) {

        Product product = getProduct(productId);

        product.deactivate();

        return repository.save(product);
    }

    public Product activateProduct(UUID productId) {

        Product product = getProduct(productId);

        product.activate();

        return repository.save(product);
    }
}