package com.flashcart.Flashcart.inventory.domain;


import java.util.Objects;
import java.util.UUID;

public class Inventory {

    private final UUID id;
    private final UUID productId;

    private final int totalQuantity;

    private int availableQuantity;
    private int reservedQuantity;
    private int soldQuantity;

    public Inventory(UUID productId, int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Quantity cannot be negative"
            );
        }

        this.id = UUID.randomUUID();
        this.productId = Objects.requireNonNull(productId);

        this.totalQuantity = quantity;
        this.availableQuantity = quantity;
        this.reservedQuantity = 0;
        this.soldQuantity = 0;
    }

    public void reserve(int quantity) {

        validateQuantity(quantity);

        if (availableQuantity < quantity) {
            throw new IllegalStateException(
                    "Insufficient available stock"
            );
        }

        availableQuantity -= quantity;
        reservedQuantity += quantity;
    }

    public void release(int quantity) {

        validateQuantity(quantity);

        if (reservedQuantity < quantity) {
            throw new IllegalStateException(
                    "Insufficient reserved stock"
            );
        }

        reservedQuantity -= quantity;
        availableQuantity += quantity;
    }

    public void confirm(int quantity) {

        validateQuantity(quantity);

        if (reservedQuantity < quantity) {
            throw new IllegalStateException(
                    "Insufficient reserved stock"
            );
        }

        reservedQuantity -= quantity;
        soldQuantity += quantity;
    }

    private void validateQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }
    }

    public UUID getId() {
        return id;
    }

    public UUID getProductId() {
        return productId;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public int getReservedQuantity() {
        return reservedQuantity;
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }
}