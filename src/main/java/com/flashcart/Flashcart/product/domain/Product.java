package com.flashcart.Flashcart.product.domain;

import com.flashcart.Flashcart.common.domain.Money;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Product {

    private final UUID id;
    private final String sku;
    private String name;
    private String description;
    private Money price;
    private boolean active=true;
    private Instant createdAt;
    private Instant updatedAt;

    public Product(String sku, String name, String description, Money price) {
        this.id = UUID.randomUUID();
        this.sku = requireNonBlank(sku,"sku");
        this.name = requireNonBlank(name,"name");
        this.description = description;
        this.price = Objects.requireNonNull(price, "Price must not be null");
        this.active = true;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }
    public void changePrice(Money newPrice) {
        Objects.requireNonNull(newPrice, "New price must not be null");
        if (this.price.equals(newPrice)) {
            return;
        }
        this.price = newPrice;
        touch();
    }

    public void rename(String newName) {
        String validated = requireNonBlank(newName, "Name");
        if (this.name.equals(validated)) {
            return;
        }
        this.name = validated;
        touch();
    }

    public void updateDescription(String description) {
        if (Objects.equals(this.description, description)) {
            return;
        }
        this.description = description;
        touch();
    }

    public void activate() {
        if (this.active) {
            return;
        }
        this.active = true;
        touch();
    }

    public void deactivate() {
        if (!this.active) {
            return;
        }
        this.active = false;
        touch();
    }



    public UUID getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Money getPrice() {
        return price;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }



    private void touch() {
        this.updatedAt = Instant.now();
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value;
    }
}
